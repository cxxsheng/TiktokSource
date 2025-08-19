package X;

import com.bytedance.android.ec.common.impl.sku.monitor.SkuApiMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.model.sku.SkuParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0De7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348160De7 {
    public static final Map<String, C348160De7> LJFF = new LinkedHashMap();
    public final SkuApiMonitor LIZ;
    public final C348170De8 LIZIZ;
    public final C348140De5 LIZJ;
    public final C348110De2 LIZLLL;
    public final C348210DeC LJ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0DeC] */
    public C348160De7(final SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = new SkuApiMonitor();
        this.LIZIZ = new C348170De8(skuParams);
        this.LIZJ = new C348140De5(skuParams);
        this.LIZLLL = new C348110De2(skuParams);
        this.LJ = new Object(skuParams) { // from class: X.0DeC
            {
                Intrinsics.checkNotNullParameter(skuParams, "skuParams");
                ECProcessMonitor.LIZ.getClass();
                C0D0S c0d0sLJIILJJIL = ECProcessMonitor.LJIILJJIL();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("EVENT_PAGE_TECHNOLOGY", "Native_Android");
                jSONObject.put("scene_type", skuParams.getSceneType());
                jSONObject.put("action_type", skuParams.getActionType());
                jSONObject.put("use_new_api", C348250DeG.LIZ(skuParams));
                ActionRateListener.LIZJ(c0d0sLJIILJJIL, jSONObject, null, false, 6);
            }
        };
    }
}
