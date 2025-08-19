package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.commodity.view.PriceCenterStrikeTextView;
import com.ss.android.ugc.aweme.discover.model.CommonText;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0YDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874860YDp extends C874880YDr {
    public final DmtTextView LJII;
    public Aweme LJIIIIZZ;
    public AwemeRawAd LJIIIZ;
    public final DmtTextView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final PriceCenterStrikeTextView LJIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C874860YDp(ViewGroup commodityContainer) {
        super(commodityContainer);
        Intrinsics.checkNotNullParameter(commodityContainer, "commodityContainer");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id._2v_res_0x7f0a04d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.ejy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.wrt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIJJI = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.ejw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIL = (PriceCenterStrikeTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        SearchViewCheckShowService.LJI().LIZLLL(commodityContainer, new Runnable() { // from class: X.0YDo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                C874860YDp c874860YDp = this.a;
                Aweme aweme = c874860YDp.LJIIIIZZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!TextUtils.equals(aid, C874790YDi.LIZ)) {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", c874860YDp.LJIIIZ, "othershow", null);
                    c19818112ZcLJ.LIZLLL("card", "refer");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
        });
    }

    @Override // X.C874880YDr
    public final void LIZ(Aweme aweme, SearchCommodityAwemeExtra searchCommodityAwemeExtra, ItemMobParam itemMobParam) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZJ.setEllipsize(null);
        super.LIZ(aweme, searchCommodityAwemeExtra, itemMobParam);
        this.LJIIIIZZ = aweme;
        this.LJIIIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (searchCommodityAwemeExtra != null) {
            String originPrice = searchCommodityAwemeExtra.getOriginPrice();
            if (originPrice != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(originPrice)) != null) {
                int iIntValue = intOrNull.intValue();
                PriceCenterStrikeTextView priceCenterStrikeTextView = this.LJIIL;
                priceCenterStrikeTextView.LJ(10.0f, 11.0f, 11.0f, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(priceCenterStrikeTextView.getContext(), R.color.__res_0x7f060198), false);
                this.LJIIL.setVisibility(0);
                this.LJIIJJI.setVisibility(8);
            } else {
                if (StringUtilsKt.isNonNullOrEmpty(searchCommodityAwemeExtra.getDisplayText())) {
                    this.LJIIJJI.setText(searchCommodityAwemeExtra.getDisplayText());
                    this.LJIIJJI.setVisibility(0);
                } else {
                    this.LJIIJJI.setVisibility(8);
                }
                this.LJIIL.setVisibility(8);
            }
            CommonText strongPricePrefix = searchCommodityAwemeExtra.getStrongPricePrefix();
            if (strongPricePrefix != null) {
                try {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strongPricePrefix.getTextColor());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.com1.sea424", "bipri1", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJIIJ.getContext(), R.color.__res_0x7f060156);
                }
                this.LJIIJ.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                this.LJIIJ.setText(strongPricePrefix.getText());
                this.LJIIJ.setVisibility(0);
            } else {
                this.LJIIJ.setVisibility(8);
            }
        }
        SearchAdDataUtils searchAdDataUtils = SearchAdDataUtils.INSTANCE;
        AwemeRawAd awemeRawAd = this.LJIIIZ;
        DmtTextView dmtTextView = this.LJII;
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        searchAdDataUtils.handleAdTag(awemeRawAd, dmtTextView, context);
    }
}
