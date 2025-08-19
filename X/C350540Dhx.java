package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.data.model.BuyNowOrderSchema;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;

/* renamed from: X.0Dhx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350540Dhx {
    public static BuyNowFragment LIZ(String str, Uri uri, BuyNowOrderSchema buyNowOrderSchema, String str2, float f) {
        BuyNowLog.LIZLLL("BuyNowFragment", "create BuyNowFragment");
        BuyNowFragment buyNowFragment = new BuyNowFragment();
        Bundle bundle = new Bundle();
        bundle.putString("PrefetchSessionId", str);
        bundle.putParcelable("Schema", uri);
        bundle.putParcelable("OrderSchema", buyNowOrderSchema);
        bundle.putString("source_btm_token", str2);
        bundle.putFloat("height_percent", f);
        buyNowFragment.setArguments(bundle);
        return buyNowFragment;
    }
}
