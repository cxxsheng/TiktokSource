package X;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343120DQl extends FeedCouponVH {
    public static final /* synthetic */ int l = 0;
    public final TextView j;
    public final TextView k;

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(FeedCard feedCard) {
        onBind(feedCard);
    }

    public C343120DQl(View view) {
        super(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._110_res_0x7f0ab627);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._111_res_0x7f0ab628);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH
    /* renamed from: h2 */
    public final void onBind(FeedCard item) {
        C343110DQk coupon;
        String strRelease;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item);
        FeedCard feedCard = this.c;
        if (feedCard != null && (coupon = feedCard.getCoupon()) != null) {
            TextView textView = this.j;
            String strLJIIIIZZ = coupon.LJIIIIZZ();
            String str = "";
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            textView.setText(strLJIIIIZZ);
            if (!C337620D5h.LIZJ(coupon.LJ())) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("有效期至");
                sb.append(coupon.LJ());
                strRelease = StringBuilderCache.release(sb);
            }
            TextView textView2 = this.k;
            StringBuilder sb2 = StringBuilderCache.get();
            String strLIZLLL = coupon.LIZLLL();
            if (strLIZLLL != null) {
                str = strLIZLLL;
            }
            sb2.append(str);
            sb2.append('\n');
            sb2.append(strRelease);
            textView2.setText(StringBuilderCache.release(sb2));
        }
    }
}
