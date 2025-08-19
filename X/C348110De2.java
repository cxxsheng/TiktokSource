package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0De2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348110De2 {
    public final SkuParams LIZ;
    public int LIZIZ;

    public C348110De2(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
    }

    public final void LIZ(boolean z) {
        int i = this.LIZIZ + 1;
        this.LIZIZ = i;
        if (i <= 1 && !z) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", ProfileManager.VERSION));
            mapMutableMapOf.putAll(StringExtensionsKt.toMap(this.LIZ.asJsonDescription()));
            C338520D8t c338520D8t = C338520D8t.LIZ;
            JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(mapMutableMapOf);
            c338520D8t.getClass();
            C338520D8t.LIZLLL(jSONObject);
        }
    }
}
