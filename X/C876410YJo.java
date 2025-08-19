package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.widget.CustomEllipsisTextView;
import com.ss.android.ugc.aweme.widget.SearchCouponContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876410YJo {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final CustomEllipsisTextView LIZJ;
    public final C876400YJn LIZLLL;
    public final ViewGroup LJ;
    public final SearchCouponContainer LJFF;
    public final ViewGroup LJI;
    public final C0YMJ LJII;
    public final ViewGroup LJIIIIZZ;
    public final C876460YJt LJIIIZ;
    public ItemMobParam LJIIJ;

    public C876410YJo(ViewGroup bottomContainer, CommodityContentRecommendListener listener, Integer num) {
        Intrinsics.checkNotNullParameter(bottomContainer, "bottomContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = bottomContainer;
        this.LIZIZ = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.ej2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CustomEllipsisTextView customEllipsisTextView = (CustomEllipsisTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = customEllipsisTextView;
        this.LIZLLL = new C876400YJn(bottomContainer);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.e_4_res_0x7f0a263d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.v___res_0x7f0a9203);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        SearchCouponContainer searchCouponContainer = (SearchCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = searchCouponContainer;
        ViewGroup recommendContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.vk__res_0x7f0a8d90);
        this.LJI = recommendContainer;
        Intrinsics.checkNotNullExpressionValue(recommendContainer, "recommendContainer");
        this.LJII = new C0YMJ(recommendContainer, listener, num);
        ViewGroup marketInfoContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.qiq);
        this.LJIIIIZZ = marketInfoContainer;
        Intrinsics.checkNotNullExpressionValue(marketInfoContainer, "marketInfoContainer");
        this.LJIIIZ = new C876460YJt(marketInfoContainer, listener, num);
        if (num != null) {
            int iIntValue = num.intValue();
            if (customEllipsisTextView != null) {
                Context context = customEllipsisTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                customEllipsisTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue, false));
            }
        }
        searchCouponContainer.setCouponTextSize(UnitUtils.sp2px(10.0d));
        searchCouponContainer.setCouponLineHeight(UnitUtils.sp2px(14.0d));
        searchCouponContainer.setListener(new C0YMY() { // from class: X.0YJp
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZIZ.LJIIJ(list);
            }
        });
    }
}
