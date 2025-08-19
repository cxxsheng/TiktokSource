package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YM8, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YM8 extends C0YK8 {
    public static final /* synthetic */ int V0 = 0;
    public ISearchCommonMobParamProvider H0;
    public boolean L0;
    public final C0YM9 P0;

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder
    public final String T2() {
        return UGCMonitor.TYPE_PHOTO;
    }

    @Override // X.C0YK8
    public final void a3(SearchAggregateCommodity searchAggregateCommodity) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
    }

    @Override // X.C0YJO
    public final String getTokenType() {
        return "commodity";
    }

    @Override // X.C0YJO
    public final String w2() {
        return "ec_result";
    }

    @Override // X.C0YK8
    public final C0YME Y2() {
        return this.P0;
    }

    @Override // X.C0YJO
    public final String u2() {
        Commodity commodity;
        String gid;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (gid = commodity.getGid()) == null) {
            return "";
        }
        return gid;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        int iLJJIJIIJIL;
        String str;
        String str2;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity == null) {
            searchAggregateCommodity = new SearchAggregateCommodity();
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProvider = this.H0;
        if (iSearchCommonMobParamProvider != null) {
            iLJJIJIIJIL = iSearchCommonMobParamProvider.LJJIJIIJIL();
        } else {
            iLJJIJIIJIL = 0;
        }
        String str3 = "";
        if (iSearchCommonMobParamProvider == null) {
            str = "";
            str2 = "";
        } else {
            str2 = iSearchCommonMobParamProvider.LJII(iLJJIJIIJIL).LIZ;
            str = iSearchCommonMobParamProvider.LJII(iLJJIJIIJIL).LIZIZ;
        }
        LogPbBean logPbBean = searchAggregateCommodity.getLogPbBean();
        if (logPbBean == null) {
            logPbBean = new LogPbBean();
        }
        String imprId = logPbBean.getImprId();
        if (imprId != null) {
            str3 = imprId;
        }
        String strLJFF = C1972707hK.LIZ.LJFF(str3);
        String enterFrom = C0YNF.LIZLLL(getContext());
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(7);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(7);
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        itemMobParam.LJII = enterFrom;
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str2);
        itemMobParam.LJIILJJIL = str3;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = logPbBean;
        itemMobParam.LJIIZILJ = getPosition();
        itemMobParam.LJIJ(str);
        itemMobParam.LIZIZ = 7;
        itemMobParam.LJJ(strLIZ);
        itemMobParam.LJIJI(strLIZ2);
        itemMobParam.LJJJJL = searchAggregateCommodity.getRawPic();
        itemMobParam.LJJJJLI = searchAggregateCommodity.getSearchCoord();
        itemMobParam.LJJJJLL = searchAggregateCommodity.getGroupId();
        itemMobParam.LJJJJZ = searchAggregateCommodity.getKeyId();
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(132));
        return itemMobParam;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        LJJIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0YM9] */
    public C0YM8(final View itemView) {
        super(itemView, null, null, null, null, null, null, null, null, null, false, 2046);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_c_res_0x7f0a9206);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final SmartImageView smartImageView = this.B;
        final CommodityContentRecommendListener commodityContentRecommendListener = (CommodityContentRecommendListener) this.N.getValue();
        this.P0 = new C0YME(viewGroup, itemView, smartImageView, commodityContentRecommendListener) { // from class: X.0YM9
            @Override // X.C0YME
            public final int LJFF(SearchAggregateCommodity searchAggregateCommodity) {
                Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
                int height = this.LJII.getHeight() + this.LJII.getPaddingTop() + this.LJII.getPaddingBottom();
                ViewGroup.LayoutParams layoutParams = this.LJII.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                int i = height + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                ViewGroup.LayoutParams layoutParams2 = this.LJII.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return (super.LJFF(searchAggregateCommodity) - (i + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin)) - ((int) C938603ev.LIZ(12));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewGroup, itemView, smartImageView, commodityContentRecommendListener, true, null, null);
                Intrinsics.checkNotNullParameter(viewGroup, "rightContainer");
                Intrinsics.checkNotNullParameter(itemView, "parent");
                Intrinsics.checkNotNullParameter(smartImageView, "coverView");
                Intrinsics.checkNotNullParameter(commodityContentRecommendListener, "listener");
            }

            @Override // X.C0YME
            public final void LIZ(SearchAggregateCommodity searchAggregateCommodity, ItemMobParam itemMobParam, boolean z, Integer num) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
                super.LIZ(searchAggregateCommodity, itemMobParam, z, num);
                ViewExtensionsKt.makeGone(this.LJII);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.x_h_res_0x7f0a9e39);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (int) C938603ev.LIZ(0));
            }
        };
    }

    public void b3(SearchAggregateCommodity searchAggregateCommodity) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (C0YK4.LIZJ(searchAggregateCommodity)) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) C085A.LIZIZ(104);
                layoutParams.height = (int) C085A.LIZIZ(116);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.width = (int) C085A.LIZIZ(104);
        layoutParams2.height = (int) C085A.LIZIZ(104);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
    }

    @Override // X.C0YJO
    public final void x2(BaseSearchResultMobEvent<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.x2(event);
        event.LJJI("is_origin_product", "2");
        event.LJJI("raw_pic", LJJJIL().LJJJJL);
        event.LJJI("search_coord", String.valueOf(LJJJIL().LJJJJLI));
        event.LJJI("group_id", String.valueOf(LJJJIL().LJJJJLL));
        event.LJJI("key_id", String.valueOf(LJJJIL().LJJJJZ));
        event.LJJI("search_keyword", LJJJIL().LJFF);
    }

    @Override // X.C0YK8, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder, X.C0YJO
    public void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.p = searchAggregateCommodity;
        super.s2(searchAggregateCommodity, i);
        b3(searchAggregateCommodity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.itemView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0YMB
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.itemView.getGlobalVisibleRect(new Rect())) {
                    C0YM8 c0ym8 = this.a;
                    if (c0ym8.L0) {
                        c0ym8.LJJIL();
                        this.a.L0 = false;
                        return;
                    }
                    return;
                }
                this.a.L0 = true;
            }
        });
    }
}
