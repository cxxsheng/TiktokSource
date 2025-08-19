package X;

import Y.AComparatorS95S0000000_45;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.HttpUrl;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.xiaomi.mipush.sdk.Constants;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: X.1A7C, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7C {
    public static final AComparatorS95S0000000_45 LIZ = new AComparatorS95S0000000_45(4);
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        C21753219y3.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OkHttp");
        sb.append("-Sent-Millis");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OkHttp");
        sb2.append("-Received-Millis");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("OkHttp");
        sb3.append("-Selected-Protocol");
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("OkHttp");
        sb4.append("-Response-Source");
        StringBuilderCache.release(sb4);
    }

    public static long LIZ(C1A7S c1a7s) {
        String strLIZ = c1a7s.LIZ("Content-Length");
        if (strLIZ == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strLIZ);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Map LIZLLL(C1A7S c1a7s) {
        TreeMap treeMap = new TreeMap(LIZ);
        int length = c1a7s.LIZ.length / 2;
        for (int i = 0; i < length; i++) {
            String strLIZIZ = c1a7s.LIZIZ(i);
            String strLIZLLL = c1a7s.LIZLLL(i);
            ArrayList arrayList = new ArrayList();
            Collection collection = (Collection) treeMap.get(strLIZIZ);
            if (collection != null) {
                arrayList.addAll(collection);
            }
            arrayList.add(strLIZLLL);
            treeMap.put(strLIZIZ, Collections.unmodifiableList(arrayList));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    public static boolean LIZIZ(String str) {
        if (!"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    public static Set<String> LJ(C1A7S c1a7s) {
        Set<String> setEmptySet = Collections.emptySet();
        int length = c1a7s.LIZ.length / 2;
        for (int i = 0; i < length; i++) {
            if ("Vary".equalsIgnoreCase(c1a7s.LIZIZ(i))) {
                String strLIZLLL = c1a7s.LIZLLL(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                String[] strArrSplit = strLIZLLL.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                for (String str : strArrSplit) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    public static Request LIZJ(C1A71 c1a71, Response response, Proxy proxy) throws UnknownHostException {
        InetAddress byName;
        InetAddress byName2;
        int i = 0;
        if (response.code() == 407) {
            c1a71.getClass();
            List<C1A7D> listChallenges = response.challenges();
            Request request = response.request();
            HttpUrl httpUrl = request.httpUrl();
            int size = listChallenges.size();
            while (i < size) {
                C1A7D c1a7d = listChallenges.get(i);
                if ("Basic".equalsIgnoreCase(c1a7d.LIZ)) {
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                    String hostName = inetSocketAddress.getHostName();
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        byName2 = ((InetSocketAddress) proxy.address()).getAddress();
                    } else {
                        byName2 = InetAddress.getByName(httpUrl.LIZLLL);
                    }
                    try {
                        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, byName2, inetSocketAddress.getPort(), httpUrl.LIZ, c1a7d.LIZIZ, c1a7d.LIZ, new URL(httpUrl.LJIIIIZZ), Authenticator.RequestorType.PROXY);
                        if (passwordAuthenticationRequestPasswordAuthentication != null) {
                            String strLIZ = C1292080jcR.LIZ(passwordAuthenticationRequestPasswordAuthentication.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()));
                            Request.Builder builderNewBuilder = request.newBuilder();
                            builderNewBuilder.header("Proxy-Authorization", strLIZ);
                            return builderNewBuilder.build();
                        }
                    } catch (MalformedURLException e) {
                        throw new RuntimeException(e);
                    }
                }
                i++;
            }
            return null;
        }
        c1a71.getClass();
        List<C1A7D> listChallenges2 = response.challenges();
        Request request2 = response.request();
        HttpUrl httpUrl2 = request2.httpUrl();
        int size2 = listChallenges2.size();
        while (i < size2) {
            C1A7D c1a7d2 = listChallenges2.get(i);
            if ("Basic".equalsIgnoreCase(c1a7d2.LIZ)) {
                String str = httpUrl2.LIZLLL;
                if (proxy != null && proxy.type() != Proxy.Type.DIRECT) {
                    byName = ((InetSocketAddress) proxy.address()).getAddress();
                } else {
                    byName = InetAddress.getByName(httpUrl2.LIZLLL);
                }
                try {
                    PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication2 = Authenticator.requestPasswordAuthentication(str, byName, httpUrl2.LJ, httpUrl2.LIZ, c1a7d2.LIZIZ, c1a7d2.LIZ, new URL(httpUrl2.LJIIIIZZ), Authenticator.RequestorType.SERVER);
                    if (passwordAuthenticationRequestPasswordAuthentication2 != null) {
                        String strLIZ2 = C1292080jcR.LIZ(passwordAuthenticationRequestPasswordAuthentication2.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication2.getPassword()));
                        Request.Builder builderNewBuilder2 = request2.newBuilder();
                        builderNewBuilder2.header("Authorization", strLIZ2);
                        return builderNewBuilder2.build();
                    }
                } catch (MalformedURLException e2) {
                    throw new RuntimeException(e2);
                }
            }
            i++;
        }
        return null;
    }
}
