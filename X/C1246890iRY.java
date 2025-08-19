package X;

import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.apicache.ShieldCache;
import kotlin.TypeCastException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iRY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246890iRY implements TimonSystem {
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ShieldFilter";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245310iP0.class);
        C0ITF c0itf = null;
        if (!(c0itfLIZIZ instanceof C1245310iP0)) {
            c0itfLIZIZ = null;
        }
        C1245310iP0 c1245310iP0 = (C1245310iP0) c0itfLIZIZ;
        if (c1245310iP0 != null && c1245310iP0.a) {
            return false;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            C1246910iRa c1246910iRa = (C1246910iRa) ((C1246990iRi) ShieldCache.LIZIZ.getValue()).LIZ.get(String.valueOf(c1246130iQK.LIZ()));
            if (c1246910iRa != null) {
                C1246920iRb c1246920iRb = new C1246920iRb(c1246130iQK.LIZ(), c1246130iQK.c, c1246130iQK.d, c1246130iQK.e, c1246130iQK.f, c1246130iQK.g);
                if (c1245310iP0 == null && !c1246910iRa.LIZ(c1246920iRb)) {
                    return false;
                }
                C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                if (c0itfLIZIZ2 instanceof C1245210iOq) {
                    c0itf = c0itfLIZIZ2;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itf;
                if (c1245210iOq != null) {
                    c1246910iRa.LIZIZ(c1246920iRb, c1245210iOq.b);
                }
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) throws JSONException {
        C1245310iP0 c1245310iP0;
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            C1246990iRi c1246990iRi = (C1246990iRi) ShieldCache.LIZIZ.getValue();
            C1246910iRa c1246910iRa = (C1246910iRa) c1246990iRi.LIZ.get(String.valueOf(c1246130iQK.LIZ()));
            if (c1246910iRa == null || c1246910iRa.LIZ) {
                return true;
            }
            C1246920iRb c1246920iRb = new C1246920iRb(c1246130iQK.LIZ(), c1246130iQK.c, c1246130iQK.d, c1246130iQK.e, c1246130iQK.f, c1246130iQK.g);
            if (c1246910iRa.LIZ(c1246920iRb)) {
                Object objLIZLLL = timonEntity.LIZLLL(C837850Wn6.class);
                if (objLIZLLL != null) {
                    JSONObject jSONObject = (JSONObject) objLIZLLL;
                    int i = c1246910iRa.LIZJ;
                    if (i > 0) {
                        jSONObject.put("shield_count", i);
                        jSONObject.put("shield_strategy", c1246910iRa.LJIIIIZZ);
                        c1245310iP0 = new C1245310iP0(false, c1246910iRa.LJII, c1246910iRa.LIZJ, 1);
                        c1246910iRa.LIZJ = 0;
                    } else {
                        c1245310iP0 = new C1245310iP0(false, false, 0, 7);
                    }
                    timonEntity.LIZ(C1245310iP0.class, c1245310iP0);
                    return true;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.pipeline.ApmParams");
            }
            timonEntity.LIZ(C1245310iP0.class, new C1245310iP0(true, false, 0, 6));
            if (c1246910iRa.LJII) {
                timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(c1246910iRa.LJ.get(c1246910iRa.LJFF.invoke(c1246920iRb)), true, false));
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }
}
