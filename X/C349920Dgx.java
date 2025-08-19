package X;

import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.common.monitor.business.SkuBusinessMonitor;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAddCartChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAptChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataBuyNowChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataOpenSkuChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataPageShowChain;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.sku.common.monitor.fps.SkuYataFpsMonitor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Dgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349920Dgx {
    public static final Map<String, C349920Dgx> LJIIL = new LinkedHashMap();
    public final SkuParams LIZ;
    public SkuYataFirstScreenDurationMonitor LIZIZ;
    public SkuBusinessMonitor LIZJ;
    public C349910Dgw LIZLLL;
    public SkuYataFpsMonitor LJ;
    public SkuYataAddCartChain LJFF;
    public SkuYataAptChain LJI;
    public SkuYataPageShowChain LJII;
    public SkuYataOpenSkuChain LJIIIIZZ;
    public SkuYataBuyNowChain LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    public final void LIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            this.LJIIJ = this.LJIIJJI;
            this.LJIIJJI = str;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pre_log_id", this.LJIIJ);
            jSONObject.put("cur_log_id", this.LJIIJJI);
            SkuBusinessMonitor skuBusinessMonitor = this.LIZJ;
            if (skuBusinessMonitor != null) {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    skuBusinessMonitor.LIZ.put(next, jSONObject.opt(next));
                }
            }
            C349910Dgw c349910Dgw = this.LIZLLL;
            if (c349910Dgw != null) {
                Iterator<String> itKeys2 = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    c349910Dgw.LIZ.put(next2, jSONObject.opt(next2));
                }
            }
        }
    }

    public C349920Dgx(SkuAbilityType skuAbilityType, SkuParams skuParams, boolean z) {
        this.LIZ = skuParams;
    }
}
