package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOF {
    public static final /* synthetic */ C0OOF LIZ = new C0OOF();

    public static boolean LIZ(ECUIPromotion promotion, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if (Intrinsics.areEqual(clickArea, "button") && !promotion.isOnSale() && !promotion.shouldCheckIfNotOnSale() && !promotion.shouldShowFindSimilar()) {
            return false;
        }
        return true;
    }
}
