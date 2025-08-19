package X;

import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.ArrayList;
import kotlin.TypeCastException;

/* renamed from: X.0iPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245670iPa implements TimonSystem {
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "SamplerSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            ArrayList<Integer> arrayList = C1247070iRq.LIZ;
            return C1247070iRq.LIZJ(((C1246130iQK) c0itfLIZLLL).LIZ());
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }
}
