package X;

import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1GMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335321GMt {
    @JvmStatic
    public static C625210OXk LIZ(C2335311GMs c2335311GMs) {
        TraceTimeMetricV2 traceTimeMetricV2;
        if (c2335311GMs != null && (traceTimeMetricV2 = c2335311GMs.LIZLLL) != null && traceTimeMetricV2.getOpTimestamp() > 0 && traceTimeMetricV2.getMsgSendTimestamp() > 0) {
            C625210OXk c625210OXk = new C625210OXk();
            c625210OXk.LIZIZ = traceTimeMetricV2.getOpTimestamp();
            c625210OXk.LIZJ = traceTimeMetricV2.getProducerDuration();
            c625210OXk.LIZLLL = traceTimeMetricV2.getConsumerDuration();
            c625210OXk.LJ = traceTimeMetricV2.getMsgSendTimestamp();
            String str = c2335311GMs.LIZIZ;
            if (str == null) {
                str = "";
            }
            c625210OXk.LJI = str;
            return c625210OXk;
        }
        return null;
    }
}
