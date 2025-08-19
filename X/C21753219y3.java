package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Protocol;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;
import okio.Buffer;

/* renamed from: X.19y3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21753219y3 {
    public static final C21753219y3 LIZ;

    public void LIZ(SSLSocket sSLSocket) {
    }

    public void LIZIZ(SSLSocket sSLSocket, String str, List<Protocol> list) {
    }

    public String LIZLLL(SSLSocket sSLSocket) {
        return null;
    }

    public X509TrustManager LJFF(SSLSocketFactory sSLSocketFactory) {
        return null;
    }

    static {
        C21753219y3 c21753219y3;
        final Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        final C1296450jjU c1296450jjU;
        try {
            try {
                try {
                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.org.conscrypt.SSLParametersImpl");
                } catch (ClassNotFoundException unused) {
                    c21753219y3 = new C21753219y3();
                }
            } catch (ClassNotFoundException unused2) {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            final C1296450jjU c1296450jjU2 = null;
            final C1296450jjU c1296450jjU3 = new C1296450jjU(null, "setUseSessionTickets", Boolean.TYPE);
            final C1296450jjU c1296450jjU4 = new C1296450jjU(null, "setHostname", String.class);
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.net.TrafficStats");
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("tagSocket", Socket.class);
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("untagSocket", Socket.class);
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.net.Network");
                c1296450jjU = new C1296450jjU(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                try {
                    c1296450jjU2 = new C1296450jjU(null, "setAlpnProtocols", byte[].class);
                } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                c1296450jjU = null;
            }
            c21753219y3 = new C21753219y3(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, c1296450jjU3, c1296450jjU4, c1296450jjU, c1296450jjU2) { // from class: X.19y2
                public final Class<?> LIZIZ;
                public final C1296450jjU<Socket> LIZJ;
                public final C1296450jjU<Socket> LIZLLL;
                public final C1296450jjU<Socket> LJ;
                public final C1296450jjU<Socket> LJFF;

                @Override // X.C21753219y3
                public final InterfaceC21753019y1 LJI(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
                    try {
                        Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
                        declaredMethod.setAccessible(true);
                        return new InterfaceC21753019y1(x509TrustManager, declaredMethod) { // from class: X.19xk
                            public final X509TrustManager LIZ;
                            public final Method LIZIZ;

                            @Override // X.InterfaceC21753019y1
                            public final X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate) {
                                try {
                                    TrustAnchor trustAnchor = (TrustAnchor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZIZ, this.LIZ, new Object[]{x509Certificate});
                                    if (trustAnchor != null) {
                                        return trustAnchor.getTrustedCert();
                                    }
                                    return null;
                                } catch (IllegalAccessException unused5) {
                                    throw new AssertionError();
                                } catch (InvocationTargetException unused6) {
                                    return null;
                                }
                            }

                            {
                                this.LIZIZ = declaredMethod;
                                this.LIZ = x509TrustManager;
                            }
                        };
                    } catch (NoSuchMethodException unused5) {
                        return super.LJI(x509TrustManager);
                    }
                }

                @Override // X.C21753219y3
                public final X509TrustManager LJFF(SSLSocketFactory sSLSocketFactory) {
                    Object objLJ = C21753219y3.LJ(sSLSocketFactory, this.LIZIZ, "sslParameters");
                    if (objLJ == null) {
                        try {
                            objLJ = C21753219y3.LJ(sSLSocketFactory, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
                        } catch (ClassNotFoundException unused5) {
                            return null;
                        }
                    }
                    X509TrustManager x509TrustManager = (X509TrustManager) C21753219y3.LJ(objLJ, X509TrustManager.class, "x509TrustManager");
                    if (x509TrustManager != null) {
                        return x509TrustManager;
                    }
                    return (X509TrustManager) C21753219y3.LJ(objLJ, X509TrustManager.class, "trustManager");
                }

                @Override // X.C21753219y3
                public final String LIZLLL(SSLSocket sSLSocket) throws Throwable {
                    boolean z;
                    C1296450jjU<Socket> c1296450jjU5 = this.LJ;
                    if (c1296450jjU5 == null) {
                        return null;
                    }
                    if (c1296450jjU5.LIZ(sSLSocket.getClass()) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return null;
                    }
                    C1296450jjU<Socket> c1296450jjU6 = this.LJ;
                    Object[] objArr = new Object[0];
                    c1296450jjU6.getClass();
                    try {
                        byte[] bArr = (byte[]) c1296450jjU6.LIZIZ(sSLSocket, objArr);
                        if (bArr == null) {
                            return null;
                        }
                        return new String(bArr, C1292090jcS.LIZJ);
                    } catch (InvocationTargetException e) {
                        Throwable targetException = e.getTargetException();
                        if (targetException instanceof RuntimeException) {
                            throw targetException;
                        }
                        AssertionError assertionError = new AssertionError("Unexpected exception");
                        assertionError.initCause(targetException);
                        throw assertionError;
                    }
                }

                @Override // X.C21753219y3
                public final void LIZJ(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
                    try {
                        socket.connect(inetSocketAddress, i);
                    } catch (AssertionError e) {
                        if (C1292090jcS.LJIIIZ(e)) {
                            throw new IOException(e);
                        }
                        throw e;
                    } catch (SecurityException e2) {
                        IOException iOException = new IOException("Exception in connect");
                        iOException.initCause(e2);
                        throw iOException;
                    }
                }

                @Override // X.C21753219y3
                public final void LIZIZ(SSLSocket sSLSocket, String str, List<Protocol> list) throws Throwable {
                    if (str != null) {
                        this.LIZJ.LIZJ(sSLSocket, Boolean.TRUE);
                        this.LIZLLL.LIZJ(sSLSocket, str);
                    }
                    C1296450jjU<Socket> c1296450jjU5 = this.LJFF;
                    if (c1296450jjU5 != null && c1296450jjU5.LIZ(sSLSocket.getClass()) != null) {
                        Object[] objArr = new Object[1];
                        Buffer buffer = new Buffer();
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            Protocol protocol = list.get(i);
                            if (protocol != Protocol.HTTP_1_0) {
                                buffer.writeByte(protocol.toString().length());
                                buffer.writeUtf8(protocol.toString());
                            }
                        }
                        objArr[0] = buffer.readByteArray();
                        C1296450jjU<Socket> c1296450jjU6 = this.LJFF;
                        c1296450jjU6.getClass();
                        try {
                            c1296450jjU6.LIZIZ(sSLSocket, objArr);
                        } catch (InvocationTargetException e) {
                            Throwable targetException = e.getTargetException();
                            if (targetException instanceof RuntimeException) {
                                throw targetException;
                            }
                            AssertionError assertionError = new AssertionError("Unexpected exception");
                            assertionError.initCause(targetException);
                            throw assertionError;
                        }
                    }
                }

                {
                    this.LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                    this.LIZJ = c1296450jjU3;
                    this.LIZLLL = c1296450jjU4;
                    this.LJ = c1296450jjU;
                    this.LJFF = c1296450jjU2;
                }
            };
        } catch (ClassNotFoundException unused5) {
            final Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.security.ssl.SSLContextImpl");
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.eclipse.jetty.alpn.ALPN");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("org.eclipse.jetty.alpn.ALPN");
                sb.append("$Provider");
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName5 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("org.eclipse.jetty.alpn.ALPN");
                sb2.append("$ClientProvider");
                final Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName6 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("org.eclipse.jetty.alpn.ALPN");
                sb3.append("$ServerProvider");
                final Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName7 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb3));
                final Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4.getMethod("put", SSLSocket.class, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName5);
                final Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4.getMethod(FetchV3Method.METHOD_GET, SSLSocket.class);
                final Method method3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4.getMethod("remove", SSLSocket.class);
                c21753219y3 = new C21753419y5(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3, method, method2, method3, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName6, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName7) { // from class: X.19y4
                    public final Method LIZJ;
                    public final Method LIZLLL;
                    public final Method LJ;
                    public final Class<?> LJFF;
                    public final Class<?> LJI;

                    @Override // X.C21753219y3
                    public final void LIZ(SSLSocket sSLSocket) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJ, null, new Object[]{sSLSocket});
                        } catch (IllegalAccessException | InvocationTargetException unused6) {
                            throw new AssertionError();
                        }
                    }

                    @Override // X.C21753219y3
                    public final String LIZLLL(SSLSocket sSLSocket) {
                        try {
                            C21753519y6 c21753519y6 = (C21753519y6) Proxy.getInvocationHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZLLL, null, new Object[]{sSLSocket}));
                            boolean z = c21753519y6.b;
                            if (!z && c21753519y6.c == null) {
                                C1A7B.LIZ.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                                return null;
                            }
                            if (z) {
                                return null;
                            }
                            return c21753519y6.c;
                        } catch (IllegalAccessException | InvocationTargetException unused6) {
                            throw new AssertionError();
                        }
                    }

                    @Override // X.C21753219y3
                    public final void LIZIZ(SSLSocket sSLSocket, String str, List<Protocol> list) {
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            Protocol protocol = list.get(i);
                            if (protocol != Protocol.HTTP_1_0) {
                                arrayList.add(protocol.toString());
                            }
                        }
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZJ, null, new Object[]{sSLSocket, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C21753219y3.class.getClassLoader(), new Class[]{this.LJFF, this.LJI}, new C21753519y6(arrayList))});
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            throw new AssertionError(e);
                        }
                    }

                    {
                        this.LIZJ = method;
                        this.LIZLLL = method2;
                        this.LJ = method3;
                        this.LJFF = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName6;
                        this.LJI = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName7;
                    }
                };
            } catch (ClassNotFoundException | NoSuchMethodException unused6) {
                c21753219y3 = new C21753419y5(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3);
            }
        }
        LIZ = c21753219y3;
    }

    public InterfaceC21753019y1 LJI(X509TrustManager x509TrustManager) {
        final X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new InterfaceC21753019y1(acceptedIssuers) { // from class: X.0HvR
            public final Map<X500Principal, List<X509Certificate>> LIZ = new LinkedHashMap();

            {
                for (X509Certificate x509Certificate : acceptedIssuers) {
                    X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                    List<X509Certificate> arrayList = this.LIZ.get(subjectX500Principal);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>(1);
                        this.LIZ.put(subjectX500Principal, arrayList);
                    }
                    arrayList.add(x509Certificate);
                }
            }

            @Override // X.InterfaceC21753019y1
            public final X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
                List<X509Certificate> list = (List) ((LinkedHashMap) this.LIZ).get(x509Certificate.getIssuerX500Principal());
                if (list == null) {
                    return null;
                }
                for (X509Certificate x509Certificate2 : list) {
                    try {
                        x509Certificate.verify(x509Certificate2.getPublicKey());
                        return x509Certificate2;
                    } catch (Exception unused) {
                    }
                }
                return null;
            }
        };
    }

    public void LIZJ(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public static <T> T LJ(Object obj, Class<T> cls, String str) {
        Object objLJ;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (obj2 == null || !cls.isInstance(obj2)) {
                    return null;
                }
                return cls.cast(obj2);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (objLJ = LJ(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) LJ(objLJ, cls, str);
    }
}
