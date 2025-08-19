package anet.channel.util;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.android.netutil.UdpConnectType;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* loaded from: classes3.dex */
public class a {
    public static volatile String a;
    public static final ConcurrentHashMap<String, Integer> b = new ConcurrentHashMap<>();

    static {
        try {
            a = b(NetworkStatusHelper.getStatus());
        } catch (Exception unused) {
        }
    }

    public static boolean a() {
        Integer num = b.get(a);
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int e() {
        SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        boolean zTestUdpConnectIpv4 = UdpConnectType.testUdpConnectIpv4();
        if (UdpConnectType.testUdpConnectIpv6()) {
            return (zTestUdpConnectIpv4 ? 1 : 0) | 2;
        }
        return zTestUdpConnectIpv4 ? 1 : 0;
    }

    public static void b() {
        a = b(NetworkStatusHelper.getStatus());
        ConcurrentHashMap<String, Integer> concurrentHashMap = b;
        if (concurrentHashMap.putIfAbsent(a, 0) != null) {
            return;
        }
        int iF = f();
        concurrentHashMap.put(a, Integer.valueOf(iF));
        String str = a;
        if (iF == 2 || iF == 3) {
            ThreadPoolExecutorFactory.submitScheduledTask(new b(str), 1500L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static int f() {
        int iE;
        try {
            iE = e();
        } catch (Throwable th) {
            ALog.e("awcn.Inet64Util", "[detectIpStack]error.", null, th, new Object[0]);
            iE = 0;
        }
        ALog.e("awcn.Inet64Util", "startIpStackDetect", null, "ip stack", Integer.valueOf(iE), "detectType", "udp_connect");
        return iE;
    }

    public static String b(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (networkStatus.isWifi()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WIFI$");
            sb.append("");
            return StringBuilderCache.release(sb);
        }
        if (networkStatus.isMobile()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(networkStatus.getType());
            sb2.append("$");
            sb2.append(NetworkStatusHelper.getApn());
            return StringBuilderCache.release(sb2);
        }
        return "UnknownNetwork";
    }
}
