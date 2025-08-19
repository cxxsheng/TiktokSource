package com.byted.cast.linkcommon.cybergarage.http;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Calendar;

/* loaded from: classes43.dex */
public class HTTPSocket {
    public InputStream sockIn;
    public OutputStream sockOut;
    public Socket socket;

    /* renamed from: com_byted_cast_linkcommon_cybergarage_http_HTTPSocket_-1799467294_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m218x957a3eb9(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1799467294);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    private OutputStream getOutputStream() {
        return this.sockOut;
    }

    public void finalize() throws IOException {
        close();
    }

    public InputStream getInputStream() {
        return this.sockIn;
    }

    public Socket getSocket() {
        return this.socket;
    }

    public String getLocalAddress() {
        return m218x957a3eb9(getSocket().getLocalAddress());
    }

    public int getLocalPort() {
        return getSocket().getLocalPort();
    }

    public boolean close() throws IOException {
        try {
            InputStream inputStream = this.sockIn;
            if (inputStream != null) {
                inputStream.close();
            }
            OutputStream outputStream = this.sockOut;
            if (outputStream != null) {
                outputStream.close();
            }
            if (getSocket() != null) {
                getSocket().close();
                return true;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean open() {
        Socket socket = getSocket();
        try {
            this.sockIn = socket.getInputStream();
            this.sockOut = socket.getOutputStream();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void setInputStream(InputStream inputStream) {
        this.sockIn = inputStream;
    }

    private void setOutputStream(OutputStream outputStream) {
        this.sockOut = outputStream;
    }

    private void setSocket(Socket socket) {
        this.socket = socket;
    }

    public HTTPSocket(Socket socket) {
        setSocket(socket);
        open();
    }

    public HTTPSocket(HTTPSocket hTTPSocket) {
        setSocket(hTTPSocket.getSocket());
        setInputStream(hTTPSocket.getInputStream());
        setOutputStream(hTTPSocket.getOutputStream());
    }

    public boolean post(HTTPResponse hTTPResponse, long j, long j2, boolean z) {
        if (hTTPResponse.hasContentInputStream()) {
            return post(hTTPResponse, hTTPResponse.getContentInputStream(), j, j2, z);
        }
        return post(hTTPResponse, hTTPResponse.getContent(), j, j2, z);
    }

    private boolean post(HTTPResponse hTTPResponse, byte[] bArr, long j, long j2, boolean z) throws IOException {
        hTTPResponse.setDate(Calendar.getInstance());
        OutputStream outputStream = getOutputStream();
        try {
            hTTPResponse.setContentLength(j2);
            outputStream.write(hTTPResponse.getHeader().getBytes());
            outputStream.write("\r\n".getBytes());
            if (z) {
                outputStream.flush();
                try {
                    outputStream.flush();
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return true;
                }
            }
            boolean zIsChunked = hTTPResponse.isChunked();
            if (zIsChunked) {
                outputStream.write(Long.toHexString(j2).getBytes());
                outputStream.write("\r\n".getBytes());
            }
            outputStream.write(bArr, (int) j, (int) j2);
            if (zIsChunked) {
                outputStream.write("\r\n".getBytes());
                outputStream.write("0".getBytes());
                outputStream.write("\r\n".getBytes());
            }
            try {
                outputStream.flush();
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                return true;
            }
        } catch (Exception unused) {
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    return false;
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return false;
                }
            }
            return false;
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    throw th;
                } catch (IOException e4) {
                    e4.printStackTrace();
                    throw th;
                }
            }
            throw th;
        }
    }

    private boolean post(HTTPResponse hTTPResponse, InputStream inputStream, long j, long j2, boolean z) throws IOException {
        long j3;
        hTTPResponse.setDate(Calendar.getInstance());
        OutputStream outputStream = getOutputStream();
        try {
            hTTPResponse.setContentLength(j2);
            outputStream.write(hTTPResponse.getHeader().getBytes());
            outputStream.write("\r\n".getBytes());
            if (z) {
                outputStream.flush();
                try {
                    outputStream.flush();
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return true;
                }
            }
            boolean zIsChunked = hTTPResponse.isChunked();
            long j4 = 0;
            if (0 < j) {
                inputStream.skip(j);
            }
            int chunkSize = HTTP.getChunkSize();
            byte[] bArr = new byte[chunkSize];
            long j5 = chunkSize;
            if (j5 < j2) {
                j3 = j5;
            } else {
                j3 = j2;
            }
            int i = inputStream.read(bArr, 0, (int) j3);
            while (i > 0 && j4 < j2) {
                if (zIsChunked) {
                    outputStream.write(Long.toHexString(i).getBytes());
                    outputStream.write("\r\n".getBytes());
                }
                outputStream.write(bArr, 0, i);
                if (zIsChunked) {
                    outputStream.write("\r\n".getBytes());
                }
                j4 += i;
                long j6 = j2 - j4;
                if (j5 < j6) {
                    j6 = j5;
                }
                i = inputStream.read(bArr, 0, (int) j6);
            }
            if (zIsChunked) {
                outputStream.write("0".getBytes());
                outputStream.write("\r\n".getBytes());
            }
            try {
                outputStream.flush();
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                return true;
            }
        } catch (Exception unused) {
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    return false;
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return false;
                }
            }
            return false;
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    throw th;
                } catch (IOException e4) {
                    e4.printStackTrace();
                    throw th;
                }
            }
            throw th;
        }
    }
}
