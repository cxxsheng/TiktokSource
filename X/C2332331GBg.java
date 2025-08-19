package X;

import com.bytedance.pia.core.metrics.MetricsType;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.pia.nsr.RecordsCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332331GBg {
    public static final C2332331GBg LIZ = new C2332331GBg();
    public static final RecordsCache LIZIZ = new RecordsCache();

    public static void LIZIZ(C2332391GBm runtime, String url, boolean z, C02IK consumer) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C2332371GBk c2332371GBk = runtime.LJIIIZ;
        MetricsType metricsType = MetricsType.NSR_PERFORMANCE;
        Map mapPlus = MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(TuplesKt.to("worker_url", url), TuplesKt.to("pia_sdk_version", "2.5.2.8-allinone"), TuplesKt.to("render_success", Boolean.valueOf(z))), consumer.LIZLLL);
        c2332371GBk.getClass();
        ThreadUtil.LIZLLL(new C0WAO(c2332371GBk, metricsType, mapPlus));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final java.lang.String r17, final long r18, final java.lang.String r20, final boolean r21, final X.C2332391GBm r22, final kotlin.jvm.functions.Function2 r23, final kotlin.jvm.functions.Function1 r24) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2332331GBg.LIZ(java.lang.String, long, java.lang.String, boolean, X.1GBm, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):void");
    }
}
