package X;

import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: X.1GOS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GOS {
    public final C2335661GOb LIZ;
    public final C1GOR LIZIZ;

    public C1GOS(C2335661GOb c2335661GOb, List<C1GOO> list) {
        C1GOW c1gow;
        this.LIZ = c2335661GOb;
        list = list == null ? new ArrayList<>() : list;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1GOO c1goo = list.get(size);
            if (c1goo instanceof C1GOW) {
                c1gow = (C1GOW) c1goo;
                if (c1gow != null) {
                    list.remove(c1gow);
                }
            }
        }
        c1gow = new C1GOW() { // from class: X.0HxD
            @Override // X.C1GOW
            public final C1GNM LIZLLL(C1GOU c1gou, int i, boolean z) {
                String str = c1gou.LIZIZ;
                Map<String, List<String>> map = c1gou.LIZLLL;
                HttpURLConnection httpURLConnection = null;
                if (TextUtils.isEmpty(str)) {
                    return C1GNM.LIZ(new IllegalArgumentException("empty url"), null);
                }
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                    try {
                        if (httpURLConnection2 instanceof HttpsURLConnection) {
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            sSLContext.init(null, null, null);
                            ((HttpsURLConnection) httpURLConnection2).setSSLSocketFactory(new SSLSocketFactory(sSLContext.getSocketFactory()) { // from class: X.0HxB
                                public static final String[] LIZIZ = {"TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3"};
                                public static final String[] LIZJ = {"TLSv1", "TLSv1.1", "TLSv1.2"};
                                public final SSLSocketFactory LIZ;

                                @Override // javax.net.ssl.SSLSocketFactory
                                public final String[] getDefaultCipherSuites() {
                                    return this.LIZ.getDefaultCipherSuites();
                                }

                                @Override // javax.net.ssl.SSLSocketFactory
                                public final String[] getSupportedCipherSuites() {
                                    return this.LIZ.getSupportedCipherSuites();
                                }

                                {
                                    this.LIZ = sSLSocketFactory;
                                }

                                public static void LIZ(Socket socket) {
                                    if (socket instanceof SSLSocket) {
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            ((SSLSocket) socket).setEnabledProtocols(LIZIZ);
                                        } else {
                                            ((SSLSocket) socket).setEnabledProtocols(LIZJ);
                                        }
                                    }
                                }

                                @Override // javax.net.SocketFactory
                                public final Socket createSocket(InetAddress inetAddress, int i2) throws IOException {
                                    Socket socketCreateSocket = this.LIZ.createSocket(inetAddress, i2);
                                    LIZ(socketCreateSocket);
                                    return socketCreateSocket;
                                }

                                @Override // javax.net.SocketFactory
                                public final Socket createSocket(String str2, int i2) throws IOException {
                                    Socket socketCreateSocket = this.LIZ.createSocket(str2, i2);
                                    LIZ(socketCreateSocket);
                                    return socketCreateSocket;
                                }

                                @Override // javax.net.SocketFactory
                                public final Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i3) throws IOException {
                                    Socket socketCreateSocket = this.LIZ.createSocket(inetAddress, i2, inetAddress2, i3);
                                    LIZ(socketCreateSocket);
                                    return socketCreateSocket;
                                }

                                @Override // javax.net.ssl.SSLSocketFactory
                                public final Socket createSocket(Socket socket, String str2, int i2, boolean z2) throws IOException {
                                    Socket socketCreateSocket = this.LIZ.createSocket(socket, str2, i2, z2);
                                    LIZ(socketCreateSocket);
                                    return socketCreateSocket;
                                }

                                @Override // javax.net.SocketFactory
                                public final Socket createSocket(String str2, int i2, InetAddress inetAddress, int i3) throws IOException {
                                    Socket socketCreateSocket = this.LIZ.createSocket(str2, i2, inetAddress, i3);
                                    LIZ(socketCreateSocket);
                                    return socketCreateSocket;
                                }
                            });
                        }
                        if (i > 0) {
                            httpURLConnection2.setConnectTimeout(i);
                            httpURLConnection2.setReadTimeout(i);
                        }
                        httpURLConnection2.setInstanceFollowRedirects(z);
                        httpURLConnection2.setUseCaches(false);
                        httpURLConnection2.setRequestMethod(c1gou.LIZJ);
                        if (map != null) {
                            for (String str2 : map.keySet()) {
                                List<String> list2 = map.get(str2);
                                if (list2 != null && list2.size() != 0) {
                                    StringBuilder sb = new StringBuilder();
                                    Iterator<String> it = list2.iterator();
                                    while (it.hasNext()) {
                                        sb.append(it.next());
                                    }
                                    String string = sb.toString();
                                    if (!TextUtils.isEmpty(string)) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, str2, string);
                                    }
                                }
                            }
                        }
                        TrafficStats.setThreadStatsTag(0);
                        httpURLConnection2.connect();
                        C1GNM c1gnm = new C1GNM(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection2), httpURLConnection2.getResponseMessage(), httpURLConnection2.getHeaderFields(), c1gou, null);
                        try {
                            C0HG8.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection2));
                            return c1gnm;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.n.int17.BuiltinNetworkInterceptor", "per1re", "java/lang/Throwable", ProfileManager.VERSION);
                            return c1gnm;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnection2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.n.int17.BuiltinNetworkInterceptor", "per1re", "java/lang/Throwable", ProfileManager.VERSION);
                            th.getMessage();
                            C1GNM c1gnmLIZ = C1GNM.LIZ(th, c1gou);
                            if (httpURLConnection != null) {
                                try {
                                    C0HG8.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
                                    return c1gnmLIZ;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.a.ad.tracker_c2s.n.int17.BuiltinNetworkInterceptor", "per1re", "java/lang/Throwable", ProfileManager.VERSION);
                                    return c1gnmLIZ;
                                }
                            }
                            return c1gnmLIZ;
                        } catch (Throwable th4) {
                            if (httpURLConnection != null) {
                                try {
                                    C0HG8.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
                                    throw th4;
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.a.ad.tracker_c2s.n.int17.BuiltinNetworkInterceptor", "per1re", "java/lang/Throwable", ProfileManager.VERSION);
                                    throw th4;
                                }
                            }
                            throw th4;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        };
        C2335661GOb c2335661GOb2 = this.LIZ;
        c1gow.LIZ = c2335661GOb2;
        C1GOR c1gor = new C1GOR(c2335661GOb2, c1gow);
        this.LIZIZ = c1gor;
        if (!list.isEmpty()) {
            Iterator<C1GOO> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    it.remove();
                }
            }
            if (!list.isEmpty()) {
                ((ArrayList) c1gor.LIZ).addAll(r1.size() - 1, list);
            }
        }
    }
}
