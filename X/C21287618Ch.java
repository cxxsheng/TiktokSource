package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21287618Ch extends AbstractC21287518Cg {
    @Override // X.AbstractC21287518Cg
    public final boolean LIZIZ(AbstractC21288118Cm tracePoint) {
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        return tracePoint instanceof C21288218Cn;
    }

    @Override // X.AbstractC21287518Cg
    public final void LIZ(List<? extends AbstractC21288118Cm> targetList, Map<String, Object> dataMap) {
        Intrinsics.checkNotNullParameter(targetList, "targetList");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        for (AbstractC21288118Cm abstractC21288118Cm : targetList) {
            Intrinsics.checkNotNull(abstractC21288118Cm, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.CommonTracePoint");
            dataMap.put(abstractC21288118Cm.LIZ, abstractC21288118Cm.LIZIZ());
        }
    }
}
