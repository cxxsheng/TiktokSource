package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.agent.instrumentation.io.StreamCompleteEvent;
import com.bytedance.apm.agent.instrumentation.transaction.TransactionState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.0jYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289710jYc extends HttpURLConnection {
    public static final C1289770jYi LIZJ = C1289830jYo.LIZ;
    public final HttpURLConnection LIZ;
    public TransactionState LIZIZ;

    @Override // java.net.URLConnection
    public final boolean getAllowUserInteraction() {
        return this.LIZ.getAllowUserInteraction();
    }

    @Override // java.net.URLConnection
    public final int getConnectTimeout() {
        return this.LIZ.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public final boolean getDefaultUseCaches() {
        return this.LIZ.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public final boolean getDoInput() {
        return this.LIZ.getDoInput();
    }

    @Override // java.net.URLConnection
    public final boolean getDoOutput() {
        return this.LIZ.getDoOutput();
    }

    @Override // java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.LIZ.getInstanceFollowRedirects();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() {
        return this.LIZ.getPermission();
    }

    @Override // java.net.URLConnection
    public final int getReadTimeout() {
        return this.LIZ.getReadTimeout();
    }

    @Override // java.net.HttpURLConnection
    public final String getRequestMethod() {
        return this.LIZ.getRequestMethod();
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getRequestProperties() {
        return this.LIZ.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public final URL getURL() {
        return this.LIZ.getURL();
    }

    @Override // java.net.URLConnection
    public final boolean getUseCaches() {
        return this.LIZ.getUseCaches();
    }

    @Override // java.net.URLConnection
    public final String toString() {
        return this.LIZ.toString();
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.LIZ.usingProxy();
    }

    @Override // java.net.URLConnection
    public final String getContentEncoding() {
        LIZJ();
        String contentEncoding = this.LIZ.getContentEncoding();
        LIZ();
        return contentEncoding;
    }

    @Override // java.net.URLConnection
    public final int getContentLength() {
        LIZJ();
        int contentLength = this.LIZ.getContentLength();
        LIZ();
        return contentLength;
    }

    @Override // java.net.URLConnection
    public final String getContentType() {
        LIZJ();
        String contentType = this.LIZ.getContentType();
        LIZ();
        return contentType;
    }

    @Override // java.net.URLConnection
    public final long getDate() {
        LIZJ();
        long date = this.LIZ.getDate();
        LIZ();
        return date;
    }

    @Override // java.net.URLConnection
    public final long getExpiration() {
        LIZJ();
        long expiration = this.LIZ.getExpiration();
        LIZ();
        return expiration;
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getHeaderFields() {
        LIZJ();
        Map<String, List<String>> headerFields = this.LIZ.getHeaderFields();
        LIZ();
        return headerFields;
    }

    @Override // java.net.URLConnection
    public final long getIfModifiedSince() {
        LIZJ();
        long ifModifiedSince = this.LIZ.getIfModifiedSince();
        LIZ();
        return ifModifiedSince;
    }

    @Override // java.net.URLConnection
    public final long getLastModified() {
        LIZJ();
        long lastModified = this.LIZ.getLastModified();
        LIZ();
        return lastModified;
    }

    public final void LIZ() {
        if (!LIZJ().LIZIZ()) {
            C1289740jYf.LIZIZ(LIZJ(), this.LIZ);
        }
    }

    public final TransactionState LIZJ() {
        if (this.LIZIZ == null) {
            TransactionState transactionState = new TransactionState();
            this.LIZIZ = transactionState;
            C1289740jYf.LIZ(transactionState, this.LIZ);
        }
        return this.LIZIZ;
    }

    @Override // java.net.URLConnection
    public final void connect() throws JSONException, IOException {
        LIZJ();
        try {
            this.LIZ.connect();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "con9", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() throws JSONException {
        TransactionState transactionState = this.LIZIZ;
        if (transactionState != null && !transactionState.LIZIZ()) {
            C1289680jYZ.LIZ(this.LIZIZ);
        }
        this.LIZ.disconnect();
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() throws JSONException, IOException {
        LIZJ();
        try {
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(this.LIZ);
            LIZ();
            return iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "getResponseCode", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() throws JSONException, IOException {
        LIZJ();
        try {
            String responseMessage = this.LIZ.getResponseMessage();
            LIZ();
            return responseMessage;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "getResponseMessage", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final Object getContent() throws JSONException, IOException {
        LIZJ();
        try {
            Object content = this.LIZ.getContent();
            int contentLength = this.LIZ.getContentLength();
            if (contentLength >= 0) {
                TransactionState transactionStateLIZJ = LIZJ();
                if (!transactionStateLIZJ.LIZIZ()) {
                    transactionStateLIZJ.LIZLLL(contentLength);
                    C1289680jYZ.LIZ(transactionStateLIZJ);
                }
            }
            return content;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "gcon2", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        LIZJ();
        try {
            return new C1289780jYj(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(this.LIZ), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "getErrorStream", "java/lang/Exception", ProfileManager.VERSION);
            C1289770jYi c1289770jYi = LIZJ;
            e.toString();
            c1289770jYi.LIZ();
            return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(this.LIZ);
        }
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() throws JSONException, IOException {
        final TransactionState transactionStateLIZJ = LIZJ();
        try {
            C1289780jYj c1289780jYj = new C1289780jYj(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(this.LIZ));
            C1289740jYf.LIZIZ(transactionStateLIZJ, this.LIZ);
            InterfaceC1289820jYn interfaceC1289820jYn = new InterfaceC1289820jYn() { // from class: X.0jYd
                @Override // X.InterfaceC1289820jYn
                public final void LIZIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException {
                    if (!transactionStateLIZJ.LIZIZ()) {
                        transactionStateLIZJ.LIZLLL(streamCompleteEvent.getBytes());
                    }
                    this.LIZIZ.LIZIZ(streamCompleteEvent.getException());
                }

                @Override // X.InterfaceC1289820jYn
                public final void LIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException {
                    if (!transactionStateLIZJ.LIZIZ()) {
                        long contentLength = this.LIZIZ.LIZ.getContentLength();
                        long bytes = streamCompleteEvent.getBytes();
                        if (contentLength < 0) {
                            contentLength = bytes;
                        }
                        transactionStateLIZJ.LIZLLL(contentLength);
                        C1289710jYc c1289710jYc = this.LIZIZ;
                        TransactionState transactionState = transactionStateLIZJ;
                        c1289710jYc.getClass();
                        C1289680jYZ.LIZ(transactionState);
                    }
                }
            };
            C1289810jYm c1289810jYm = c1289780jYj.b;
            synchronized (c1289810jYm.LIZIZ) {
                c1289810jYm.LIZIZ.add(interfaceC1289820jYn);
            }
            return c1289780jYj;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "ginpstr1", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() throws JSONException, IOException {
        final TransactionState transactionStateLIZJ = LIZJ();
        try {
            C1289800jYl c1289800jYl = new C1289800jYl(this.LIZ.getOutputStream());
            InterfaceC1289820jYn interfaceC1289820jYn = new InterfaceC1289820jYn() { // from class: X.0jYe
                @Override // X.InterfaceC1289820jYn
                public final void LIZIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException {
                    if (!transactionStateLIZJ.LIZIZ()) {
                        transactionStateLIZJ.LJ(streamCompleteEvent.getBytes());
                    }
                    this.LIZIZ.LIZIZ(streamCompleteEvent.getException());
                }

                @Override // X.InterfaceC1289820jYn
                public final void LIZ(StreamCompleteEvent streamCompleteEvent) throws JSONException, NumberFormatException {
                    if (!transactionStateLIZJ.LIZIZ()) {
                        String requestProperty = this.LIZIZ.LIZ.getRequestProperty("content-length");
                        long bytes = streamCompleteEvent.getBytes();
                        if (requestProperty != null) {
                            try {
                                bytes = Long.parseLong(requestProperty);
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension$2", "streamComplete", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            }
                        }
                        transactionStateLIZJ.LJ(bytes);
                        C1289710jYc c1289710jYc = this.LIZIZ;
                        TransactionState transactionState = transactionStateLIZJ;
                        c1289710jYc.getClass();
                        C1289680jYZ.LIZ(transactionState);
                    }
                }
            };
            C1289810jYm c1289810jYm = c1289800jYl.c;
            synchronized (c1289810jYm.LIZIZ) {
                c1289810jYm.LIZIZ.add(interfaceC1289820jYn);
            }
            return c1289800jYl;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "getOutputStream", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.LIZ.getRequestProperty(str);
    }

    @Override // java.net.URLConnection
    public final void setAllowUserInteraction(boolean z) {
        this.LIZ.setAllowUserInteraction(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setChunkedStreamingMode(int i) {
        this.LIZ.setChunkedStreamingMode(i);
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i) {
        this.LIZ.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public final void setDefaultUseCaches(boolean z) {
        this.LIZ.setDefaultUseCaches(z);
    }

    @Override // java.net.URLConnection
    public final void setDoInput(boolean z) {
        this.LIZ.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public final void setDoOutput(boolean z) {
        this.LIZ.setDoOutput(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i) {
        this.LIZ.setFixedLengthStreamingMode(i);
    }

    @Override // java.net.URLConnection
    public final void setIfModifiedSince(long j) {
        this.LIZ.setIfModifiedSince(j);
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z) {
        this.LIZ.setInstanceFollowRedirects(z);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i) {
        this.LIZ.setReadTimeout(i);
    }

    @Override // java.net.URLConnection
    public final void setUseCaches(boolean z) {
        this.LIZ.setUseCaches(z);
    }

    public C1289710jYc(HttpURLConnection httpURLConnection) {
        super(httpURLConnection.getURL());
        this.LIZ = httpURLConnection;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        LIZJ();
        String headerField = this.LIZ.getHeaderField(i);
        LIZ();
        return headerField;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) {
        LIZJ();
        String headerFieldKey = this.LIZ.getHeaderFieldKey(i);
        LIZ();
        return headerFieldKey;
    }

    public final void LIZIZ(Exception exc) throws JSONException {
        TransactionState transactionStateLIZJ = LIZJ();
        C1289740jYf.LIZJ(transactionStateLIZJ, exc);
        if (!transactionStateLIZJ.LIZIZ()) {
            C1289740jYf.LIZIZ(transactionStateLIZJ, this.LIZ);
            C1289680jYZ.LIZ(transactionStateLIZJ);
        }
    }

    @Override // java.net.URLConnection
    public final Object getContent(Class[] clsArr) throws JSONException, IOException {
        LIZJ();
        try {
            Object content = this.LIZ.getContent(clsArr);
            LIZ();
            return content;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "gcon2", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        LIZJ();
        String headerField = this.LIZ.getHeaderField(str);
        LIZ();
        return headerField;
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException, JSONException {
        LIZJ();
        try {
            this.LIZ.setRequestMethod(str);
        } catch (ProtocolException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.HttpURLConnectionExtension", "setRequestMethod", "java/net/ProtocolException", ProfileManager.VERSION);
            LIZIZ(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) throws JSONException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(this.LIZ, str, str2);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) throws JSONException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(this.LIZ, str, str2);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final long getHeaderFieldDate(String str, long j) {
        LIZJ();
        long headerFieldDate = this.LIZ.getHeaderFieldDate(str, j);
        LIZ();
        return headerFieldDate;
    }

    @Override // java.net.URLConnection
    public final int getHeaderFieldInt(String str, int i) {
        LIZJ();
        int headerFieldInt = this.LIZ.getHeaderFieldInt(str, i);
        LIZ();
        return headerFieldInt;
    }
}
