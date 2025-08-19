package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334200Cwh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context) {
        if (context != null && C337140D3l.LJFF()) {
            InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(context).asyncInflate();
            inflateTransactionAsyncInflate.addTarget(C323230Cf0.LIZ(), 1);
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cc0, 1);
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d34f1, 1);
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d3403, 1);
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d340a, 1);
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cd7, 1);
            inflateTransactionAsyncInflate.commit();
        }
    }

    public static void LIZ(Activity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C337140D3l.LJFF()) {
            return;
        }
        int i = C332540Cu1.LIZIZ;
        if (i != 3 && i != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(activity).asyncInflate();
            inflateTransactionAsyncInflate.addTarget(C323230Cf0.LIZ(), 1, "ec_commerce_anchor_v4_nav_area");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0ce1, 1, "ec_commerce_anchor_v4_tabs_area");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cc0, 1, "ec_commerce_anchor_v4_bottom_button_layout");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0d53, 1, "ec_commerce_layout_anchor_v4_head_view");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d3402, 3, "shopping_anchor_v4_indicator_layout");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cbc, 2, "ec_commerce_anchor_v3_video_host_layout");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cca, 1, "ec_commerce_anchor_v4_featured_comment_layout");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0ccb, 1, "ec_commerce_anchor_v4_featured_show_layout");
            inflateTransactionAsyncInflate.commit();
            return;
        }
        ShoppingAsyncCacheInflater shoppingAsyncCacheInflater = ShoppingAsyncCacheInflater.Companion.get(activity);
        CachedInflateTransaction cachedInflateTransactionAsyncInflate = shoppingAsyncCacheInflater.asyncInflate();
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0d53, 1);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d3402, 3);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cbc, 2);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cce, 1);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cca, 1);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0ccb, 1);
        cachedInflateTransactionAsyncInflate.commit();
        CachedInflateTransaction cachedInflateTransactionAsyncInflate2 = shoppingAsyncCacheInflater.asyncInflate();
        cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0d50, 1);
        cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0ce6, 1);
        cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0cb2, 6);
        cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0ce4, 4);
        cachedInflateTransactionAsyncInflate2.addTarget("ec_anchor_v4_text_with_one_icon", 50, new ICachedAsyncInflater.ViewCreator() { // from class: X.0Cto
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
            public final View createView(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                return new TextWithOneIconElementView(activity2, null, 0 == true ? 1 : 0, 30);
            }
        });
        cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0cd6, 1);
        cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0cd5, 1);
        cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0ce5, 3);
        cachedInflateTransactionAsyncInflate2.commit();
        CachedInflateTransaction cachedInflateTransactionAsyncInflate3 = shoppingAsyncCacheInflater.asyncInflate();
        cachedInflateTransactionAsyncInflate3.addTarget(C323230Cf0.LIZ(), 1);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0ce1, 1);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d0cc0, 1);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d3403, 24);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d33ff, 3);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d33fa, 1);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d33fe, 1);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d3400, 1);
        cachedInflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d3406, 1);
        cachedInflateTransactionAsyncInflate3.commit();
        CachedInflateTransaction cachedInflateTransactionAsyncInflate4 = shoppingAsyncCacheInflater.asyncInflate();
        cachedInflateTransactionAsyncInflate4.addTarget("ec_commerce_anchor_v3_recommend_live_layout", 12, new ICachedAsyncInflater.ViewCreator() { // from class: X.0Cwi
            @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
            public final View createView(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                return new C334380Cwz(activity2);
            }
        });
        cachedInflateTransactionAsyncInflate4.addTarget("ec_commerce_anchor_v3_recommend_product_layout", 12, new ICachedAsyncInflater.ViewCreator() { // from class: X.0Cwj
            @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
            public final View createView(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                return new C334390Cx0(activity2);
            }
        });
        cachedInflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0cbb, 1);
        cachedInflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0cc6, 1);
        cachedInflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0cd1, 3);
        cachedInflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d33fc, 1);
        cachedInflateTransactionAsyncInflate4.commit();
    }
}
