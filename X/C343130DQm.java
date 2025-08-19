package X;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343130DQm extends FeedCouponVH {
    public static final /* synthetic */ int k = 0;
    public final TextView j;

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(FeedCard feedCard) {
        onBind(feedCard);
    }

    public C343130DQm(View view) {
        super(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._110_res_0x7f0ab627);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH
    /* renamed from: h2 */
    public final void onBind(FeedCard item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item);
        this.c = item;
        C343110DQk coupon = item.getCoupon();
        if (coupon == null) {
            return;
        }
        TextView textView = this.j;
        String strLJIIIIZZ = coupon.LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "商品券";
        }
        textView.setText(strLJIIIIZZ);
    }
}
