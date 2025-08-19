package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439970nSy {
    public static final C1439970nSy LIZ = new C1439970nSy();
    public static final Map<String, Pair<Long, Object>> LIZIZ = new LinkedHashMap();

    public static float LIZJ() {
        float screenFps = ((InterfaceC1439980nSz) Annie.LJIIIZ(InterfaceC1439980nSz.class, "host")).getScreenFps();
        if (screenFps < 0.0f) {
            return 60.0f;
        }
        return screenFps;
    }

    public final synchronized Object LIZIZ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map<String, Pair<Long, Object>> map = LIZIZ;
        if (map.containsKey("network_time")) {
            Object obj = ((LinkedHashMap) map).get("network_time");
            Intrinsics.checkNotNull(obj);
            if (jElapsedRealtime - ((Number) ((Pair) obj).getFirst()).longValue() < 5000) {
                Object obj2 = ((LinkedHashMap) map).get("network_time");
                Intrinsics.checkNotNull(obj2);
                return ((Pair) obj2).getSecond();
            }
        }
        int effectiveConnectionType = ((InterfaceC1439980nSz) Annie.LJIIIZ(InterfaceC1439980nSz.class, "host")).getEffectiveConnectionType();
        map.put("network_time", new Pair<>(Long.valueOf(jElapsedRealtime), Integer.valueOf(effectiveConnectionType)));
        return Integer.valueOf(effectiveConnectionType);
    }

    public final synchronized float LIZ(Context context) {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map<String, Pair<Long, Object>> map = LIZIZ;
        if (map.containsKey("temperature")) {
            Object obj = ((LinkedHashMap) map).get("temperature");
            Intrinsics.checkNotNull(obj);
            if (jElapsedRealtime - ((Number) ((Pair) obj).getFirst()).longValue() < 5000) {
                Object obj2 = ((LinkedHashMap) map).get("temperature");
                Intrinsics.checkNotNull(obj2);
                Object second = ((Pair) obj2).getSecond();
                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Float");
                return ((Float) second).floatValue();
            }
        }
        float intExtra = -1.0f;
        if (context != null && (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
            intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("temperature", -10) / 10.0f;
        }
        map.put("temperature", new Pair<>(Long.valueOf(jElapsedRealtime), Float.valueOf(intExtra)));
        return intExtra;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized double LIZLLL(android.content.Context r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L89
            java.util.Map<java.lang.String, kotlin.Pair<java.lang.Long, java.lang.Object>> r6 = X.C1439970nSy.LIZIZ     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "memory_info"
            boolean r0 = r6.containsKey(r0)     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L4d
            java.lang.String r1 = "memory_info"
            r0 = r6
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L89
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L89
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L89
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> L89
            java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Throwable -> L89
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L89
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L89
            long r3 = r7 - r0
            r1 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4d
            java.lang.String r0 = "memory_info"
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6     // Catch: java.lang.Throwable -> L89
            java.lang.Object r0 = r6.get(r0)     // Catch: java.lang.Throwable -> L89
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L89
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> L89
            java.lang.Object r1 = r0.getSecond()     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Double"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L89
            java.lang.Double r1 = (java.lang.Double) r1     // Catch: java.lang.Throwable -> L89
            double r0 = r1.doubleValue()     // Catch: java.lang.Throwable -> L89
            monitor-exit(r9)
            return r0
        L4d:
            if (r10 == 0) goto L70
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r10.getSystemService(r0)     // Catch: java.lang.Throwable -> L89
            boolean r0 = r1 instanceof android.app.ActivityManager     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L70
            android.app.ActivityManager$MemoryInfo r0 = new android.app.ActivityManager$MemoryInfo     // Catch: java.lang.Throwable -> L89
            r0.<init>()     // Catch: java.lang.Throwable -> L89
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Throwable -> L89
            r1.getMemoryInfo(r0)     // Catch: java.lang.Throwable -> L89
            long r0 = r0.availMem     // Catch: java.lang.Throwable -> L89
            double r4 = (double) r0     // Catch: java.lang.Throwable -> L89
            r0 = 4652218415073722368(0x4090000000000000, double:1024.0)
            double r4 = r4 / r0
            double r4 = r4 / r0
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L75
        L70:
            r4 = 4652996869306187776(0x4092c40000000000, double:1201.0)
        L75:
            java.lang.String r3 = "memory_info"
            kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Throwable -> L89
            java.lang.Long r1 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L89
            java.lang.Double r0 = java.lang.Double.valueOf(r4)     // Catch: java.lang.Throwable -> L89
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L89
            r6.put(r3, r2)     // Catch: java.lang.Throwable -> L89
            monitor-exit(r9)
            return r4
        L89:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1439970nSy.LIZLLL(android.content.Context):double");
    }
}
