package X;

import com.bytedance.android.ec.model.sku.SkuParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348250DeG {
    public static boolean LIZ(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        if ((C02YE.LIZ() == 2 || C02YE.LIZ() == 3) && skuParams.getUsePrerenderSku() && C348120De3.LIZ(skuParams.getSkuPrerenderId())) {
            return true;
        }
        return false;
    }
}
