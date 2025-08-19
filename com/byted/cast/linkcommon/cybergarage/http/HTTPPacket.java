package com.byted.cast.linkcommon.cybergarage.http;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.byted.cast.linkcommon.cybergarage.util.StringUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Calendar;
import java.util.StringTokenizer;
import java.util.Vector;

/* loaded from: classes43.dex */
public class HTTPPacket {
    public CommandExecuteStatus commandExecuteStatus;
    public byte[] content;
    public InputStream contentInput;
    public String firstLine;
    public Vector httpHeaderList;
    public ContextManager.CastContext mCastContext;
    public CastLogger mCastLogger;
    public CastMonitor mCastMonitor;
    public String version;

    public CommandExecuteStatus getCommandExecuteStatus() {
        return this.commandExecuteStatus;
    }

    public byte[] getContent() {
        return this.content;
    }

    public InputStream getContentInputStream() {
        return this.contentInput;
    }

    public String getFirstLine() {
        return this.firstLine;
    }

    public String getVersion() {
        return this.version;
    }

    public String getCacheControl() {
        return getHeaderValue("CACHE-CONTROL");
    }

    public String getConnection() {
        return getHeaderValue("Connection");
    }

    public String getContentLanguage() {
        return getHeaderValue("Content-Language");
    }

    public long getContentLength() {
        return getLongHeaderValue("Content-Length");
    }

    public long getContentRangeFirstPosition() {
        return getContentRange()[0];
    }

    public long getContentRangeInstanceLength() {
        return getContentRange()[2];
    }

    public long getContentRangeLastPosition() {
        return getContentRange()[1];
    }

    public String getContentType() {
        return getHeaderValue("Content-Type");
    }

    public String getDate() {
        return getHeaderValue("Date");
    }

    public String getHost() {
        return getHeaderValue("HOST");
    }

    public int getNHeaders() {
        return this.httpHeaderList.size();
    }

    public String getServer() {
        return getHeaderValue("SERVER");
    }

    public String getTransferEncoding() {
        return getHeaderValue("Transfer-Encoding");
    }

    public boolean hasConnection() {
        return hasHeader("Connection");
    }

    public boolean hasContentInputStream() {
        if (this.contentInput != null) {
            return true;
        }
        return false;
    }

    public boolean hasTransferEncoding() {
        return hasHeader("Transfer-Encoding");
    }

    public void clearHeaders() {
        this.httpHeaderList.clear();
        this.httpHeaderList = new Vector();
    }

    public boolean hasContent() {
        if (this.content.length > 0) {
            return true;
        }
        return false;
    }

    public boolean hasFirstLine() {
        if (this.firstLine.length() > 0) {
            return true;
        }
        return false;
    }

    public HTTPPacket() {
        this.firstLine = "";
        this.httpHeaderList = new Vector();
        this.content = new byte[0];
        this.contentInput = null;
    }

    public boolean hasContentRange() {
        if (!hasHeader("Content-Range") && !hasHeader("Range")) {
            return false;
        }
        return true;
    }

    public void init() {
        setFirstLine("");
        clearHeaders();
        setContent(new byte[0], false);
        setContentInputStream(null);
    }

    public boolean isChunked() {
        String transferEncoding;
        if (!hasTransferEncoding() || (transferEncoding = getTransferEncoding()) == null) {
            return false;
        }
        return transferEncoding.equalsIgnoreCase("Chunked");
    }

    public boolean isCloseConnection() {
        String connection;
        if (!hasConnection() || (connection = getConnection()) == null) {
            return false;
        }
        return connection.equalsIgnoreCase("close");
    }

    public boolean isKeepAliveConnection() {
        String connection;
        if (!hasConnection() || (connection = getConnection()) == null) {
            return false;
        }
        return connection.equalsIgnoreCase("Keep-Alive");
    }

    public String getContentString() {
        String charSet = getCharSet();
        if (charSet != null && charSet.length() > 0) {
            try {
                return new String(this.content, charSet);
            } catch (Exception e) {
                this.mCastLogger.e(e.getMessage());
                return new String(this.content);
            }
        }
        return new String(this.content);
    }

    public String getHeaderString() {
        StringBuffer stringBuffer = new StringBuffer();
        int nHeaders = getNHeaders();
        for (int i = 0; i < nHeaders; i++) {
            HTTPHeader header = getHeader(i);
            stringBuffer.append(header.getName());
            stringBuffer.append(": ");
            stringBuffer.append(header.getValue());
            stringBuffer.append("\r\n");
        }
        return stringBuffer.toString();
    }

    public String getCharSet() {
        String lowerCase;
        int iIndexOf;
        String contentType = getContentType();
        if (contentType == null || (iIndexOf = (lowerCase = contentType.toLowerCase()).indexOf("charset")) < 0) {
            return "";
        }
        int i = iIndexOf + 7 + 1;
        String str = new String(lowerCase.getBytes(), i, lowerCase.length() - i);
        if (str.length() < 0) {
            return "";
        }
        if (str.charAt(0) == '\"') {
            str = str.substring(1, str.length() - 1);
        }
        if (str.length() < 0) {
            return "";
        }
        if (str.charAt(str.length() - 1) == '\"') {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }

    public long[] getContentRange() {
        long[] jArr = {0, 0, 0};
        if (!hasContentRange()) {
            return jArr;
        }
        String headerValue = getHeaderValue("Content-Range");
        if (headerValue.length() <= 0) {
            headerValue = getHeaderValue("Range");
        }
        if (headerValue.length() <= 0) {
            return jArr;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(headerValue, " =");
        if (!stringTokenizer.hasMoreTokens()) {
            return jArr;
        }
        stringTokenizer.nextToken(" ");
        if (!stringTokenizer.hasMoreTokens()) {
            return jArr;
        }
        try {
            jArr[0] = Long.parseLong(stringTokenizer.nextToken(" -"));
        } catch (NumberFormatException unused) {
        }
        if (!stringTokenizer.hasMoreTokens()) {
            return jArr;
        }
        try {
            jArr[1] = Long.parseLong(stringTokenizer.nextToken("-/"));
        } catch (NumberFormatException unused2) {
        }
        if (!stringTokenizer.hasMoreTokens()) {
            return jArr;
        }
        try {
            jArr[2] = Long.parseLong(stringTokenizer.nextToken("/"));
        } catch (NumberFormatException unused3) {
        }
        return jArr;
    }

    private void setFirstLine(String str) {
        this.firstLine = str;
    }

    public void setCommandExecuteStatus(CommandExecuteStatus commandExecuteStatus) {
        this.commandExecuteStatus = commandExecuteStatus;
    }

    public void setContentInputStream(InputStream inputStream) {
        this.contentInput = inputStream;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void addHeader(HTTPHeader hTTPHeader) {
        this.httpHeaderList.add(hTTPHeader);
    }

    public String getStringHeaderValue(String str) {
        return getStringHeaderValue(str, "\"", "\"");
    }

    public boolean read(HTTPSocket hTTPSocket) {
        init();
        return set(hTTPSocket);
    }

    public boolean set(InputStream inputStream) {
        return set(inputStream, false);
    }

    public void setCacheControl(String str) {
        setHeader("CACHE-CONTROL", str);
    }

    public void setConnection(String str) {
        setHeader("Connection", str);
    }

    public void setContent(byte[] bArr) {
        setContent(bArr, true);
    }

    public void setContentLanguage(String str) {
        setHeader("Content-Language", str);
    }

    public void setContentLength(long j) {
        setLongHeader("Content-Length", j);
    }

    public void setContentType(String str) {
        setHeader("Content-Type", str);
    }

    public void setServer(String str) {
        setHeader("SERVER", str);
    }

    public void setTransferEncoding(String str) {
        setHeader("Transfer-Encoding", str);
    }

    public HTTPHeader getHeader(int i) {
        return (HTTPHeader) this.httpHeaderList.get(i);
    }

    public String getHeaderValue(String str) {
        HTTPHeader header = getHeader(str);
        if (header == null) {
            return "";
        }
        return header.getValue();
    }

    public boolean hasHeader(String str) {
        if (getHeader(str) != null) {
            return true;
        }
        return false;
    }

    public boolean set(HTTPSocket hTTPSocket) {
        return set(hTTPSocket.getInputStream());
    }

    public void setCacheControl(int i) {
        setCacheControl("max-age", i);
    }

    public void setDate(Calendar calendar) {
        setHeader("Date", new Date(calendar).getDateString());
    }

    public String getFirstLineToken(int i) {
        StringTokenizer stringTokenizer = new StringTokenizer(this.firstLine, " ");
        String strNextToken = "";
        for (int i2 = 0; i2 <= i; i2++) {
            if (!stringTokenizer.hasMoreTokens()) {
                return "";
            }
            strNextToken = stringTokenizer.nextToken();
        }
        return strNextToken;
    }

    public int getIntegerHeaderValue(String str) {
        HTTPHeader header = getHeader(str);
        if (header == null) {
            return 0;
        }
        return StringUtil.toInteger(header.getValue());
    }

    public long getLongHeaderValue(String str) {
        HTTPHeader header = getHeader(str);
        if (header == null) {
            return 0L;
        }
        return StringUtil.toLong(header.getValue());
    }

    public void setContent(String str) {
        setContent(str, true);
    }

    public void setHeader(HTTPHeader hTTPHeader) {
        setHeader(hTTPHeader.getName(), hTTPHeader.getValue());
    }

    public HTTPPacket(ContextManager.CastContext castContext) {
        this.firstLine = "";
        this.httpHeaderList = new Vector();
        this.content = new byte[0];
        this.contentInput = null;
        this.mCastContext = castContext;
        this.mCastLogger = ContextManager.getLogger(castContext);
        this.mCastMonitor = ContextManager.getMonitor(this.mCastContext);
        setVersion(HTTP.VERSION);
        setContentInputStream(null);
    }

    public HTTPHeader getHeader(String str) {
        int nHeaders = getNHeaders();
        for (int i = 0; i < nHeaders; i++) {
            HTTPHeader header = getHeader(i);
            String name = header.getName();
            if (!TextUtils.isEmpty(name) && name.equalsIgnoreCase(str)) {
                return header;
            }
        }
        return null;
    }

    public void set(HTTPPacket hTTPPacket) {
        setFirstLine(hTTPPacket.getFirstLine());
        clearHeaders();
        int nHeaders = hTTPPacket.getNHeaders();
        for (int i = 0; i < nHeaders; i++) {
            addHeader(hTTPPacket.getHeader(i));
        }
        setContent(hTTPPacket.getContent());
    }

    public void setHost(String str) {
        if (HostInterface.isIPv6Address(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(str);
            sb.append("]");
            str = StringBuilderCache.release(sb);
        }
        setHeader("HOST", str);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004e -> B:24:0x0051). Please report as a decompilation issue!!! */
    private String readLine(BufferedInputStream bufferedInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1];
        try {
            try {
                try {
                    int i = bufferedInputStream.read(bArr);
                    while (i > 0) {
                        byte b = bArr[0];
                        if (b == 10) {
                            break;
                        }
                        if (b != 13) {
                            byteArrayOutputStream.write(b);
                        }
                        i = bufferedInputStream.read(bArr);
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e) {
                        e.printStackTrace();
                        throw th;
                    }
                }
            } catch (InterruptedIOException unused) {
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
            } catch (IOException e2) {
                this.mCastLogger.e(e2.getMessage());
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return byteArrayOutputStream.toString();
    }

    public void setHeader(String str, long j) {
        setHeader(str, Long.toString(j));
    }

    public void setIntegerHeader(String str, int i) {
        setHeader(str, Integer.toString(i));
    }

    public void setLongHeader(String str, long j) {
        setHeader(str, Long.toString(j));
    }

    public void setStringHeader(String str, String str2) {
        setStringHeader(str, str2, "\"", "\"");
    }

    public void addHeader(String str, String str2) {
        this.httpHeaderList.add(new HTTPHeader(str, str2));
    }

    public void setContent(byte[] bArr, boolean z) {
        this.content = bArr;
        if (z) {
            setContentLength(bArr.length);
        }
    }

    public void setHeader(String str, int i) {
        setHeader(str, Integer.toString(i));
    }

    public void setCacheControl(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("=");
        sb.append(Integer.toString(i));
        setHeader("CACHE-CONTROL", StringBuilderCache.release(sb));
    }

    public void setContent(String str, boolean z) {
        setContent(str.getBytes(), z);
    }

    public void setHeader(String str, String str2) {
        HTTPHeader header = getHeader(str);
        if (header != null) {
            header.setValue(str2);
        } else {
            addHeader(str, str2);
        }
    }

    public HTTPPacket(ContextManager.CastContext castContext, InputStream inputStream) {
        this.firstLine = "";
        this.httpHeaderList = new Vector();
        this.content = new byte[0];
        this.contentInput = null;
        this.mCastContext = castContext;
        this.mCastLogger = ContextManager.getLogger(castContext);
        this.mCastMonitor = ContextManager.getMonitor(this.mCastContext);
        setVersion(HTTP.VERSION);
        set(inputStream);
        setContentInputStream(null);
    }

    public void setHost(String str, int i) {
        if (HostInterface.isIPv6Address(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(str);
            sb.append("]");
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(Integer.toString(i));
        setHeader("HOST", StringBuilderCache.release(sb2));
    }

    public HTTPPacket(ContextManager.CastContext castContext, HTTPPacket hTTPPacket) {
        this.firstLine = "";
        this.httpHeaderList = new Vector();
        this.content = new byte[0];
        this.contentInput = null;
        this.mCastContext = castContext;
        this.mCastLogger = ContextManager.getLogger(castContext);
        this.mCastMonitor = ContextManager.getMonitor(this.mCastContext);
        setVersion(HTTP.VERSION);
        set(hTTPPacket);
        setContentInputStream(null);
    }

    public boolean set(InputStream inputStream, boolean z) throws IOException, NumberFormatException {
        long contentLength;
        String line;
        long j;
        long j2;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            String line2 = readLine(bufferedInputStream);
            if (line2 != null && line2.length() > 0) {
                setFirstLine(line2);
                if (new HTTPStatus(line2).getStatusCode() == 100) {
                    String line3 = readLine(bufferedInputStream);
                    while (line3 != null && line3.length() > 0) {
                        HTTPHeader hTTPHeader = new HTTPHeader(line3);
                        if (hTTPHeader.hasName()) {
                            setHeader(hTTPHeader);
                        }
                        line3 = readLine(bufferedInputStream);
                    }
                    String line4 = readLine(bufferedInputStream);
                    if (line4 == null || line4.length() <= 0) {
                        return true;
                    }
                    setFirstLine(line4);
                }
                String line5 = readLine(bufferedInputStream);
                while (line5 != null && line5.length() > 0) {
                    HTTPHeader hTTPHeader2 = new HTTPHeader(line5);
                    if (hTTPHeader2.hasName()) {
                        setHeader(hTTPHeader2);
                    }
                    line5 = readLine(bufferedInputStream);
                }
                if (z) {
                    setContent("", false);
                    return true;
                }
                boolean zIsChunked = isChunked();
                if (zIsChunked) {
                    try {
                        line = readLine(bufferedInputStream);
                    } catch (Exception e) {
                        Debug.warning("set ", e);
                    }
                    if (line != null) {
                        contentLength = Long.parseLong(line.trim(), 16);
                    } else {
                        contentLength = 0;
                    }
                } else {
                    contentLength = getContentLength();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                for (long j3 = 0; j3 < contentLength; j3 = 0) {
                    long chunkSize = HTTP.getChunkSize();
                    if (contentLength > chunkSize) {
                        j = chunkSize;
                    } else {
                        j = contentLength;
                    }
                    byte[] bArr = new byte[(int) j];
                    long j4 = 0;
                    while (j4 < contentLength) {
                        long j5 = contentLength - j4;
                        if (chunkSize < j5) {
                            j5 = chunkSize;
                        }
                        try {
                            int i = bufferedInputStream.read(bArr, 0, (int) j5);
                            if (i < 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                            j4 += i;
                        } catch (Exception e2) {
                            this.mCastLogger.d(e2.getMessage());
                        }
                    }
                    if (!zIsChunked) {
                        break;
                    }
                    long j6 = 0;
                    try {
                        do {
                            j2 = 2;
                            long jSkip = bufferedInputStream.skip(j2 - j6);
                            if (jSkip >= 0) {
                                j6 += jSkip;
                            }
                            break;
                        } while (j6 < j2);
                        break;
                        String line6 = readLine(bufferedInputStream);
                        contentLength = Long.parseLong(new String(line6.getBytes(), 0, line6.length() - 2), 16);
                    } catch (Exception unused) {
                    }
                }
                setContent(byteArrayOutputStream.toByteArray(), false);
                return true;
            }
            Debug.warning("HTTPPacket set firstLine is null");
            CommandExecuteStatus commandExecuteStatus = new CommandExecuteStatus();
            commandExecuteStatus.setPlayErrorCode(22530003);
            commandExecuteStatus.setDescription("BDDLNA failed due to invalid status with response from server");
            commandExecuteStatus.setException("BDDLNA failed due to invalid status with response from server");
            setCommandExecuteStatus(commandExecuteStatus);
            return false;
        } catch (Exception e3) {
            this.mCastLogger.d(e3.getMessage());
            CommandExecuteStatus commandExecuteStatus2 = new CommandExecuteStatus();
            commandExecuteStatus2.setPlayErrorCode(22530004);
            commandExecuteStatus2.setDescription("BDDLNA failed due to parse http stream exception");
            commandExecuteStatus2.setException(e3.getLocalizedMessage());
            setCommandExecuteStatus(commandExecuteStatus2);
            return false;
        }
    }

    public String getStringHeaderValue(String str, String str2, String str3) {
        String headerValue = getHeaderValue(str);
        if (headerValue.startsWith(str2)) {
            headerValue = headerValue.substring(1, headerValue.length());
        }
        if (headerValue.endsWith(str3)) {
            return headerValue.substring(0, headerValue.length() - 1);
        }
        return headerValue;
    }

    public void setContentRange(long j, long j2, long j3) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("bytes ");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(Long.toString(j));
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(Long.toString(j2));
        sb3.append("/");
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease3);
        if (0 < j3) {
            string = Long.toString(j3);
        } else {
            string = "*";
        }
        sb4.append(string);
        setHeader("Content-Range", StringBuilderCache.release(sb4));
    }

    public void setStringHeader(String str, String str2, String str3, String str4) {
        if (!str2.startsWith(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append(str2);
            str2 = StringBuilderCache.release(sb);
        }
        if (!str2.endsWith(str4)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(str4);
            str2 = StringBuilderCache.release(sb2);
        }
        setHeader(str, str2);
    }
}
