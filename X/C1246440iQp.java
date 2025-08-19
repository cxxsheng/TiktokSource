package X;

import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246440iQp implements TimonSystem {
    public static final C1246440iQp LIZ = new C1246440iQp();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "TraceBuilderSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246450iQq.class);
        if (c0itfLIZLLL != null) {
            C1246450iQq c1246450iQq = (C1246450iQq) c0itfLIZLLL;
            c1246450iQq.f = C025Y.LIZ(c1246450iQq.a);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.TraceInfo");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246420iQn.class);
        if (c0itfLIZLLL != null) {
            C1246420iQn c1246420iQn = (C1246420iQn) c0itfLIZLLL;
            C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C1246450iQq.class);
            if (c0itfLIZLLL2 != null) {
                C1246450iQq c1246450iQq = (C1246450iQq) c0itfLIZLLL2;
                HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
                AbstractC1246530iQy abstractC1246530iQyLIZ = C1246540iQz.LIZ(c1246420iQn.b);
                ApiConfig apiConfig = abstractC1246530iQyLIZ.LIZLLL(c1246420iQn.b);
                Throwable th = c1246450iQq.a;
                String canonicalName = abstractC1246530iQyLIZ.getClass().getCanonicalName();
                String str = c1246450iQq.g;
                StringBuilder sb = StringBuilderCache.get();
                Intrinsics.checkExpressionValueIsNotNull(apiConfig, "apiConfig");
                sb.append(apiConfig.LIZLLL);
                sb.append(".kt");
                AbstractC1246530iQy.LIZJ(canonicalName, str, StringBuilderCache.release(sb), th);
                c1246450iQq.f = C025Y.LIZ(c1246450iQq.a);
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.TraceInfo");
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.RuleValidateParams");
    }
}
