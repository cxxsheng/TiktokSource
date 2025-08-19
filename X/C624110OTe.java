package X;

import android.text.TextUtils;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;

/* renamed from: X.0OTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624110OTe implements IOpenPromotionListParams {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
    public final String getCouponId() {
        return null;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
    public final String entryName() {
        if (TextUtils.isEmpty(this.LIZJ)) {
            return "live_shopping_cart";
        }
        return this.LIZJ;
    }

    public C624110OTe(String str, boolean z, boolean z2) {
        this.LIZJ = str;
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
