package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.widget.SearchCouponContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876470YJu {
    public final ViewGroup LIZ;
    public final TextView LIZIZ;
    public final SmartImageView LIZJ;
    public final SearchCouponContainer LIZLLL;
    public final ConstraintLayout LJ;
    public final C876510YJy LJFF;
    public final ViewGroup LJI;
    public final C0YMG LJII;
    public ItemMobParam LJIIIIZZ;

    public C876470YJu(ViewGroup container, CommodityContentRecommendListener listener) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ej2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = textView;
        this.LIZJ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.cover);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.v___res_0x7f0a9203);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SearchCouponContainer searchCouponContainer = (SearchCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LIZLLL = searchCouponContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ul__res_0x7f0a8749);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = new C876510YJy(container, null);
        ViewGroup recommendContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.vk__res_0x7f0a8d90);
        this.LJI = recommendContainer;
        Intrinsics.checkNotNullExpressionValue(recommendContainer, "recommendContainer");
        this.LJII = new C0YMG(recommendContainer, listener, null);
        searchCouponContainer.setCouponTextSize(UnitUtils.sp2px(10.0d));
        searchCouponContainer.setCouponLineHeight(UnitUtils.sp2px(14.0d));
        TextViewCompat.setLineHeight(textView, UnitUtils.sp2px(19.6d));
    }
}
