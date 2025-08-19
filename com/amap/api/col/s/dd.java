package com.amap.api.col.s;

import android.content.Context;
import android.net.SSLSessionCache;
import android.os.Build;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bl;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes41.dex */
public final class dd extends SSLSocketFactory {
    public SSLSocketFactory a;
    public Context b;
    public SSLContext c;

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getDefaultCipherSuites();
            }
        } catch (Throwable th) {
            cl.c(th, "myssl", "gdcs");
        }
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getSupportedCipherSuites();
            }
        } catch (Throwable th) {
            cl.c(th, "myssl", "gscs");
        }
        return new String[0];
    }

    public final void a() {
        int i = Build.VERSION.SDK_INT;
        if (bl.f.c && this.b != null && this.c != null) {
            int i2 = bl.f.d;
            if (i2 > 17 && i > i2) {
                return;
            }
            SSLSessionCache sSLSessionCache = new SSLSessionCache(this.b);
            if (i < 28) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSLSessionCache.getClass().getMethod(bw.c("MaW5zdGFsbA"), SSLSessionCache.class, SSLContext.class), sSLSessionCache, new Object[]{sSLSessionCache, this.c});
                    return;
                } catch (Throwable th) {
                    cl.c(th, "myssl", "isc1");
                    a(sSLSessionCache);
                    return;
                }
            }
            a(sSLSessionCache);
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        boolean z;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                Socket socketCreateSocket = sSLSocketFactory.createSocket();
                a(socketCreateSocket);
                b(socketCreateSocket);
                return socketCreateSocket;
            }
            return null;
        } finally {
            if (z) {
            }
        }
    }

    public static Socket a(Socket socket) {
        try {
            if (bl.f.b && (socket instanceof SSLSocket)) {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.2"});
                return socket;
            }
        } catch (Throwable th) {
            cl.c(th, "myssl", "stlv2");
        }
        return socket;
    }

    private void a(SSLSessionCache sSLSessionCache) {
        SSLContext sSLContext = this.c;
        if (sSLContext == null) {
            return;
        }
        try {
            SSLSessionContext clientSessionContext = sSLContext.getClientSessionContext();
            Field declaredField = sSLSessionCache.getClass().getDeclaredField(bw.c("UbVNlc3Npb25DYWNoZQ"));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(sSLSessionCache);
            Method[] methods = clientSessionContext.getClass().getMethods();
            String strC = bw.c("Yc2V0UGVyc2lzdGVudENhY2hl");
            for (Method method : methods) {
                if (method.getName().equals(strC)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, clientSessionContext, new Object[]{obj});
                    return;
                }
            }
        } catch (Throwable th) {
            cl.c(th, "myssl", "isc2");
        }
    }

    public static void b(Socket socket) {
        int i = Build.VERSION.SDK_INT;
        if (!bl.f.c || !bl.f.e || !(socket instanceof SSLSocket)) {
            return;
        }
        int i2 = bl.f.f;
        int i3 = bl.f.d;
        if (i2 > i3) {
            i2 = i3;
        }
        if (i2 > 17 && i > i2) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(socket.getClass().getMethod(bw.c("Cc2V0VXNlU2Vzc2lvblRpY2tldHM"), Boolean.TYPE), socket, new Object[]{Boolean.TRUE});
        } catch (Throwable th) {
            cl.c(th, "myssl", "sust");
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                Socket socketCreateSocket = sSLSocketFactory.createSocket(str, i);
                a(socketCreateSocket);
                b(socketCreateSocket);
                return socketCreateSocket;
            }
            return null;
        } catch (Throwable th) {
            cl.c(th, "myssl", "cs3");
            if ((th instanceof UnknownHostException) || (th instanceof IOException)) {
                throw th;
            }
            return null;
        }
    }

    public dd(Context context, SSLContext sSLContext) {
        if (context != null) {
            try {
                this.b = context.getApplicationContext();
            } catch (Throwable th) {
                try {
                    cl.c(th, "myssl", "<init>");
                    try {
                        if (this.c == null) {
                            this.c = SSLContext.getDefault();
                        }
                    } catch (Throwable th2) {
                        cl.c(th2, "myssl", "<init2>");
                    }
                    try {
                        if (this.a == null) {
                            this.a = (SSLSocketFactory) SSLSocketFactory.getDefault();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        cl.c(th3, "myssl", "<init3>");
                        return;
                    }
                } catch (Throwable th4) {
                    try {
                        if (this.c == null) {
                            this.c = SSLContext.getDefault();
                        }
                    } catch (Throwable th5) {
                        cl.c(th5, "myssl", "<init2>");
                    }
                    try {
                        if (this.a == null) {
                            this.a = (SSLSocketFactory) SSLSocketFactory.getDefault();
                            throw th4;
                        }
                        throw th4;
                    } catch (Throwable th6) {
                        cl.c(th6, "myssl", "<init3>");
                        throw th4;
                    }
                }
            }
        }
        this.c = sSLContext;
        if (sSLContext != null) {
            this.a = sSLContext.getSocketFactory();
        }
        try {
            if (this.c == null) {
                this.c = SSLContext.getDefault();
            }
        } catch (Throwable th7) {
            cl.c(th7, "myssl", "<init2>");
        }
        try {
            if (this.a == null) {
                this.a = (SSLSocketFactory) SSLSocketFactory.getDefault();
            }
        } catch (Throwable th8) {
            cl.c(th8, "myssl", "<init3>");
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i) {
        boolean z;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                Socket socketCreateSocket = sSLSocketFactory.createSocket(inetAddress, i);
                a(socketCreateSocket);
                b(socketCreateSocket);
                return socketCreateSocket;
            }
            return null;
        } finally {
            if (z) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        boolean z;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                Socket socketCreateSocket = sSLSocketFactory.createSocket(inetAddress, i, inetAddress2, i2);
                a(socketCreateSocket);
                b(socketCreateSocket);
                return socketCreateSocket;
            }
            return null;
        } finally {
            if (z) {
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i, boolean z) {
        boolean z2;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, str, i, z);
                a(socketCreateSocket);
                b(socketCreateSocket);
                return socketCreateSocket;
            }
            return null;
        } finally {
            if (z2) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                Socket socketCreateSocket = sSLSocketFactory.createSocket(str, i, inetAddress, i2);
                a(socketCreateSocket);
                b(socketCreateSocket);
                return socketCreateSocket;
            }
            return null;
        } catch (Throwable th) {
            cl.c(th, "myssl", "cs4");
            if ((th instanceof UnknownHostException) || (th instanceof IOException)) {
                throw th;
            }
            return null;
        }
    }
}
