package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874770YDg extends C874800YDj {
    public final DmtTextView LJ;
    public Aweme LJFF;
    public AwemeRawAd LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C874770YDg(ViewGroup commodityContainer) {
        super(commodityContainer);
        Intrinsics.checkNotNullParameter(commodityContainer, "commodityContainer");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id._2v_res_0x7f0a04d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SearchViewCheckShowService.LJI().LIZLLL(commodityContainer, new Runnable() { // from class: X.0YDh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                C874770YDg c874770YDg = this.a;
                Aweme aweme = c874770YDg.LJFF;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!TextUtils.equals(aid, C874790YDi.LIZ)) {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", c874770YDg.LJI, "othershow", null);
                    c19818112ZcLJ.LIZLLL("card", "refer");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
        });
    }

    @Override // X.C874800YDj
    public final void LIZ(SearchMixFeed searchMixFeed, ItemMobParam itemMobParam, Function1<? super SearchCommodityAwemeExtra, Unit> cb) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(cb, "cb");
        super.LIZ(searchMixFeed, itemMobParam, cb);
        this.LJFF = searchMixFeed.getAweme();
        Aweme aweme = searchMixFeed.getAweme();
        ViewGroup.LayoutParams layoutParams = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        this.LJI = awemeRawAdLIZIZ;
        TextView textView = this.LIZJ;
        if (textView != null) {
            layoutParams = textView.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = UnitUtils.dp2px(11.0d);
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
        }
        SearchAdDataUtils searchAdDataUtils = SearchAdDataUtils.INSTANCE;
        AwemeRawAd awemeRawAd = this.LJI;
        DmtTextView dmtTextView = this.LJ;
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        searchAdDataUtils.handleAdTag(awemeRawAd, dmtTextView, context);
    }
}
