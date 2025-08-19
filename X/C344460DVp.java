package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentProductCardView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344460DVp {
    public static final C344460DVp LIZ = new C344460DVp();
    public static ShoppingAsyncCacheInflater LIZIZ;
    public static boolean LIZJ;

    public static void LIZ(Activity activity) {
        CachedInflateTransaction cachedInflateTransactionAsyncInflate;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZJ) {
            ShoppingAsyncCacheInflater shoppingAsyncCacheInflater = ShoppingAsyncCacheInflater.Companion.get(activity);
            LIZIZ = shoppingAsyncCacheInflater;
            CachedInflateTransaction cachedInflateTransactionAsyncInflate2 = null;
            if (shoppingAsyncCacheInflater != null) {
                cachedInflateTransactionAsyncInflate2 = shoppingAsyncCacheInflater.asyncInflate();
            }
            if (cachedInflateTransactionAsyncInflate2 != null) {
                cachedInflateTransactionAsyncInflate2.addTarget("ec_commerce_anchor_v3_item_comment_lite", 9, new ICachedAsyncInflater.ViewCreator() { // from class: X.0DVr
                    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                    public final View createView(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        return new C15TZ(activity2);
                    }
                });
                cachedInflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0d03, 9);
                cachedInflateTransactionAsyncInflate2.commit();
            }
            ShoppingAsyncCacheInflater shoppingAsyncCacheInflater2 = LIZIZ;
            if (shoppingAsyncCacheInflater2 != null && (cachedInflateTransactionAsyncInflate = shoppingAsyncCacheInflater2.asyncInflate()) != null) {
                cachedInflateTransactionAsyncInflate.addTarget("ec_commerce_comment_product_info_layout", 9, new ICachedAsyncInflater.ViewCreator() { // from class: X.0DMK
                    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                    public final View createView(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        return new CommentProductCardView(activity2, null, 6);
                    }
                });
                cachedInflateTransactionAsyncInflate.addTarget("ec_commerce_anchor_v3_item_comment_append", 9, new ICachedAsyncInflater.ViewCreator() { // from class: X.0DVs
                    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                    public final View createView(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        return new C281140AtJ(activity2);
                    }
                });
                cachedInflateTransactionAsyncInflate.addTarget("ec_commerce_comment_media_item_view", 40, new ICachedAsyncInflater.ViewCreator() { // from class: X.0DVq
                    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                    public final View createView(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        return new C20568215Tp(activity2, null, 0);
                    }
                });
                cachedInflateTransactionAsyncInflate.commit();
            }
        }
    }
}
