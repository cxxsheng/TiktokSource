package com.bytedance.android.gamecp.common.monitor_v1;

import X.C19721611z9;
import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.cache.LruCache;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS493S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes35.dex */
public final class FMPMonitorTracker {
    public static final FMPMonitorTracker LIZ = new FMPMonitorTracker();
    public static final LruCache<String, C19721611z9> LIZIZ = new LruCache<>(10);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(12));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(11));
    public static final ConcurrentHashMap<String, Runnable> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LJFF = new ConcurrentHashMap<>();
    public static String LJI = "empty_track_id";

    public static Handler LJ() {
        return (Handler) LIZLLL.getValue();
    }

    public static boolean LIZLLL() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    public static C19721611z9 LJI(String str) {
        return LIZIZ.LIZIZ(str);
    }

    public static void LIZJ(final String trackId, boolean z) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        if (!LIZLLL()) {
            return;
        }
        if (z) {
            LIZIZ.LIZ(trackId);
            LJFF.remove(trackId);
        }
        LJ().post(new Runnable() { // from class: X.11zL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnableRemove = FMPMonitorTracker.LJ.remove(trackId);
                if (runnableRemove != null) {
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    QmiHandler.removeCallbacks2(FMPMonitorTracker.LJ(), runnableRemove);
                }
            }
        });
    }

    public static C19721611z9 LJFF(String str, String str2) {
        C19721611z9 c19721611z9LJI;
        if (!LIZLLL() || str2 == null || str2.length() == 0 || (c19721611z9LJI = LJI(str)) == null) {
            return null;
        }
        if (!c19721611z9LJI.LJFF.containsKey(str2)) {
            c19721611z9LJI.LJFF.put(str2, new C19721611z9(str, str2, c19721611z9LJI.LIZLLL));
        }
        return c19721611z9LJI.LJFF.get(str2);
    }

    public static void LJIILJJIL(final String trackId, final String str) {
        String str2;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        if (LIZLLL()) {
            ConcurrentHashMap<String, String> concurrentHashMap = LJFF;
            String str3 = concurrentHashMap.get(trackId);
            if (str3 == null || str3.length() == 0) {
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                concurrentHashMap.put(trackId, str2);
            }
            LJ().post(new Runnable() { // from class: X.11zI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    C19721611z9 c19721611z9LJFF = FMPMonitorTracker.LJFF(trackId, str);
                    if (c19721611z9LJFF == null) {
                        return;
                    }
                    c19721611z9LJFF.LJIIIZ = true;
                    long j = jElapsedRealtime - c19721611z9LJFF.LIZLLL;
                    c19721611z9LJFF.LJII.put("render_begin", String.valueOf(j));
                    c19721611z9LJFF.LJII.put("fcp_v2_render_begin", String.valueOf(j));
                }
            });
        }
    }

    public final void LJIILLIIL(final String trackId, final String reason) {
        String str;
        long j;
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LIZLLL()) {
            return;
        }
        Runnable runnableRemove = LJ.remove(trackId);
        if (runnableRemove != null) {
            QmiHandler.removeCallbacks2(LJ(), runnableRemove);
        }
        if (Intrinsics.areEqual(reason, "exit_early")) {
            LIZ(this, trackId, "exit_time", String.valueOf(SystemClock.elapsedRealtime()), true, 16);
            j = 2500;
        } else {
            if (HostProxy.getHostService().getHostAppService().isAppBackground()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            LIZ(this, trackId, "is_host_background", str, true, 16);
            j = 0;
        }
        LJ().postDelayed(new Runnable() { // from class: X.11zE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                C19721611z9 c19721611z9LJI = FMPMonitorTracker.LJI(trackId);
                if (c19721611z9LJI == null) {
                    return;
                }
                if (c19721611z9LJI.LIZJ == -1) {
                    FMPMonitorTracker.LIZ(fMPMonitorTracker, trackId, "fail_reason", reason, false, 8);
                    FMPMonitorTracker.LJIJ(trackId, null, true);
                }
                Handler handlerLJ = FMPMonitorTracker.LJ();
                final String str2 = trackId;
                handlerLJ.post(new Runnable() { // from class: X.11zP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FMPMonitorTracker.LIZIZ.LIZ(str2);
                        FMPMonitorTracker.LJFF.remove(str2);
                    }
                });
            }
        }, j);
    }

    public static void LJII(final long j, final String trackId, final String action) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!LIZLLL()) {
            return;
        }
        LJ().post(new Runnable() { // from class: X.11zF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19722011zD c19722011zD;
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                C19721611z9 c19721611z9LJI = FMPMonitorTracker.LJI(trackId);
                if (c19721611z9LJI == null || (c19722011zD = c19721611z9LJI.LJI.get(action)) == null) {
                    return;
                }
                c19722011zD.LIZJ = (j - c19721611z9LJI.LIZLLL) - c19722011zD.LIZ;
            }
        });
    }

    public static void LJIIJJI(final String trackId, final String moduleName, final String action) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(action, "action");
        if (LIZLLL()) {
            LJ().post(new Runnable() { // from class: X.11zG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19722011zD c19722011zD;
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    C19721611z9 c19721611z9LJFF = FMPMonitorTracker.LJFF(trackId, moduleName);
                    if (c19721611z9LJFF == null || (c19722011zD = c19721611z9LJFF.LJI.get(action)) == null) {
                        return;
                    }
                    c19722011zD.LIZJ = (jElapsedRealtime - c19721611z9LJFF.LIZLLL) - c19722011zD.LIZ;
                }
            });
        }
    }

    public static void LJIJ(String str, String str2, boolean z) {
        C19721611z9 c19721611z9LJFF;
        Long longOrNull;
        if (!LIZLLL()) {
            return;
        }
        Runnable runnableRemove = LJ.remove(str);
        if (runnableRemove != null) {
            QmiHandler.removeCallbacks2(LJ(), runnableRemove);
        }
        C19721611z9 c19721611z9LJI = LJI(str);
        if (c19721611z9LJI == null || c19721611z9LJI.LIZJ == 1) {
            return;
        }
        if (z && (str2 == null || str2.length() == 0)) {
            c19721611z9LJFF = LJFF(str, LJFF.get(str));
        } else {
            c19721611z9LJFF = LJFF(str, str2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonObject jsonObject = new JsonObject();
        AFLambdaS493S0000000_39 aFLambdaS493S0000000_39 = AFLambdaS493S0000000_39.get$arr$(1);
        aFLambdaS493S0000000_39.invoke(c19721611z9LJI, linkedHashMap, jsonObject);
        aFLambdaS493S0000000_39.invoke(c19721611z9LJFF, linkedHashMap, jsonObject);
        jsonObject.addProperty("local_time", String.valueOf(c19721611z9LJI.LJ));
        String str3 = c19721611z9LJI.LJIIIIZZ.get("exit_time");
        if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue > 0) {
                jsonObject.addProperty("exit_duration", String.valueOf(jLongValue - c19721611z9LJI.LIZLLL));
            }
        }
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, jsonObject.toString());
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("module_name", str2);
        }
        c19721611z9LJI.LIZJ = z ? 1 : 0;
        linkedHashMap.put("result", String.valueOf(z ? 1 : 0));
        HostProxy.getHostService().getLogService().logV3(c19721611z9LJI.LIZIZ, linkedHashMap);
    }

    public static void LJIILIIL(final long j, final String trackId, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        if (!LIZLLL()) {
            return;
        }
        LJ().post(new Runnable() { // from class: X.11zC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                long j2;
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                C19721611z9 c19721611z9LJFF = FMPMonitorTracker.LJFF(trackId, str);
                if (c19721611z9LJFF == null) {
                    return;
                }
                c19721611z9LJFF.LJIIJ = true;
                c19721611z9LJFF.LJII.put("render_duration", String.valueOf(j));
                c19721611z9LJFF.LJII.put("fcp_v2_render_duration", String.valueOf(j));
                String str3 = c19721611z9LJFF.LJII.get("render_begin");
                if (str3 != null) {
                    j2 = Long.parseLong(str3);
                } else {
                    j2 = 0;
                }
                long j3 = j + j2;
                c19721611z9LJFF.LJII.put("fmp_time", String.valueOf(j3));
                c19721611z9LJFF.LJII.put("fcp_v2_time", String.valueOf(j3));
                c19721611z9LJFF.LJII.put("fmp_result_type", String.valueOf(str2));
                c19721611z9LJFF.LJII.put("fcp_v2_result_type", String.valueOf(str2));
                FMPMonitorTracker.LJIIZILJ(trackId, str, c19721611z9LJFF, j3);
            }
        });
    }

    public static void LJIIL(final String trackId, final String moduleName, final String action, final String durationKey) {
        final boolean z = false;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(durationKey, "durationKey");
        if (LIZLLL()) {
            ConcurrentHashMap<String, String> concurrentHashMap = LJFF;
            String str = concurrentHashMap.get(trackId);
            if (str == null || str.length() == 0) {
                concurrentHashMap.put(trackId, moduleName);
            }
            LJ().post(new Runnable() { // from class: X.11zK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    C19721611z9 c19721611z9LJFF = FMPMonitorTracker.LJFF(trackId, moduleName);
                    if (c19721611z9LJFF == null) {
                        return;
                    }
                    c19721611z9LJFF.LJI.put(action, new C19722011zD(durationKey, z, jElapsedRealtime - c19721611z9LJFF.LIZLLL));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static String LJIILL(final String trackEvent, String str, final long j, int i) {
        ?? trackId = str;
        if ((i & 2) != 0) {
            trackId = "empty_track_id";
        }
        if ((i & 4) != 0) {
            j = SystemClock.elapsedRealtime();
        }
        Intrinsics.checkNotNullParameter(trackEvent, "trackEvent");
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        if (LIZLLL()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = trackId;
            if (trackId.length() == 0 || Intrinsics.areEqual((Object) trackId, "empty_track_id")) {
                String deviceId = HostProxy.getHostService().getHostContext().getDeviceId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(deviceId);
                sb.append('#');
                sb.append(System.currentTimeMillis());
                objectRef.element = StringBuilderCache.release(sb);
            }
            LJ().post(new Runnable() { // from class: X.11zA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LruCache<String, C19721611z9> lruCache = FMPMonitorTracker.LIZIZ;
                    String str2 = objectRef.element;
                    lruCache.LIZJ(str2, new C19721611z9(str2, trackEvent, j));
                    final Ref.ObjectRef<String> objectRef2 = objectRef;
                    Runnable runnable = new Runnable() { // from class: X.11zO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FMPMonitorTracker.LIZ.LJIILLIIL(objectRef2.element, "time_out");
                        }
                    };
                    FMPMonitorTracker.LJ.put(objectRef2.element, runnable);
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    FMPMonitorTracker.LJ().postDelayed(runnable, 20000 - (SystemClock.elapsedRealtime() - j));
                }
            });
            return (String) objectRef.element;
        }
        return trackId;
    }

    public static void LJIIZILJ(String str, String str2, C19721611z9 c19721611z9, long j) {
        long jLongValue;
        Long longOrNull;
        C19721611z9 c19721611z9LJI = LJI(str);
        if (c19721611z9LJI == null) {
            return;
        }
        String str3 = c19721611z9LJI.LJIIIIZZ.get("exit_time");
        if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0 && c19721611z9LJI.LIZLLL + j > jLongValue) {
            return;
        }
        if (c19721611z9.LJIIIZ && !c19721611z9.LJIIJ) {
            return;
        }
        if (c19721611z9.LJIIJJI && !c19721611z9.LJIIL) {
            return;
        }
        LJIJ(str, str2, false);
    }

    public static void LJIIIZ(final long j, final String trackId, final String action, final String durationKey, final boolean z) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(durationKey, "durationKey");
        if (!LIZLLL()) {
            return;
        }
        LJ().post(new Runnable() { // from class: X.11zJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                C19721611z9 c19721611z9LJI = FMPMonitorTracker.LJI(trackId);
                if (c19721611z9LJI == null) {
                    return;
                }
                c19721611z9LJI.LJI.put(action, new C19722011zD(durationKey, z, j - c19721611z9LJI.LIZLLL));
            }
        });
    }

    public static void LIZ(FMPMonitorTracker fMPMonitorTracker, final String trackId, final String field, final String str, final boolean z, int i) {
        boolean z2 = false;
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        fMPMonitorTracker.getClass();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(field, "field");
        if (LIZLLL()) {
            if (z2) {
                LJ().post(new Runnable() { // from class: X.11zM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FMPMonitorTracker fMPMonitorTracker2 = FMPMonitorTracker.LIZ;
                        C19721611z9 c19721611z9LJI = FMPMonitorTracker.LJI(trackId);
                        if (c19721611z9LJI == null) {
                            return;
                        }
                        if (z) {
                            c19721611z9LJI.LJIIIIZZ.put(field, str);
                        } else {
                            c19721611z9LJI.LJII.put(field, str);
                        }
                    }
                });
                return;
            }
            C19721611z9 c19721611z9LJI = LJI(trackId);
            if (c19721611z9LJI == null) {
                return;
            }
            if (z) {
                c19721611z9LJI.LJIIIIZZ.put(field, str);
            } else {
                c19721611z9LJI.LJII.put(field, str);
            }
        }
    }

    public static void LIZIZ(final String trackId, final String moduleName, final String field, final String str, boolean z, int i) {
        final boolean z2 = z;
        boolean z3 = false;
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            z3 = true;
        }
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(field, "field");
        if (LIZLLL()) {
            if (z3) {
                LJ().post(new Runnable() { // from class: X.11zN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                        C19721611z9 c19721611z9LJFF = FMPMonitorTracker.LJFF(trackId, moduleName);
                        if (c19721611z9LJFF == null) {
                            return;
                        }
                        if (z2) {
                            c19721611z9LJFF.LJIIIIZZ.put(field, str);
                        } else {
                            c19721611z9LJFF.LJII.put(field, str);
                        }
                    }
                });
                return;
            }
            C19721611z9 c19721611z9LJFF = LJFF(trackId, moduleName);
            if (c19721611z9LJFF == null) {
                return;
            }
            if (z2) {
                c19721611z9LJFF.LJIIIIZZ.put(field, str);
            } else {
                c19721611z9LJFF.LJII.put(field, str);
            }
        }
    }
}
