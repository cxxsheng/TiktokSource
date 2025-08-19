package X;

import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349170Dfk {
    public static final boolean LIZ(SkuItemInfoVO skuItemInfoVO) {
        Intrinsics.checkNotNullParameter(skuItemInfoVO, "<this>");
        Integer delayDescStyle = skuItemInfoVO.getDelayDescStyle();
        if (delayDescStyle != null && delayDescStyle.intValue() == 1) {
            return true;
        }
        return false;
    }
}
