package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Y78, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y78 extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int v = 0;
    public final View k;
    public SearchHorizontalData l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f2521m;
    public final SearchVideoView n;
    public final LinearGradientDraweeView o;
    public final DmtTextView p;
    public final DmtTextView q;
    public ItemMobParam r;
    public Map<String, ? extends Object> s;

    /* renamed from: t, reason: collision with root package name */
    public final C0Y77 f2522t;
    public C0Y79 u;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final ImageView j2() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final SearchVideoView l2() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder, X.InterfaceC872110Y3a
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final C0Y79 q2() {
        C0Y79 c0y79 = this.u;
        if (c0y79 != null) {
            return c0y79;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
        return null;
    }

    @Subscribe
    public final void onVideoStatusEventChange(C871930Y2i c871930Y2i) {
        SearchVideoDataProvider searchVideoDataProviderT0;
        p pVarLIZJ;
        Aweme aweme;
        if (c871930Y2i != null && c871930Y2i.LIZJ == 4) {
            SearchHorizontalData searchHorizontalData = this.l;
            String aid = null;
            if (searchHorizontalData != null && searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.l;
                if (searchHorizontalData2 != null && (aweme = searchHorizontalData2.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (TextUtils.equals(aid, c871930Y2i.LJFF) && (searchVideoDataProviderT0 = T0()) != null && (pVarLIZJ = searchVideoDataProviderT0.LIZJ()) != null) {
                    pVarLIZJ.LIZLLL = -1L;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y78(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.k = parent;
        Context context = itemView.getContext();
        this.f2521m = context;
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.n = searchVideoView;
        this.o = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa__res_0x7f0a5ff4);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_3);
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        Intrinsics.checkNotNullExpressionValue(context, "context");
        T0();
        this.f2522t = new C0Y77(context, c0y8u, mContainerStatusProvider);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        EventBusWrapper.register(this);
    }

    public final void p2(SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2, List<? extends Aweme> awemeList) throws Resources.NotFoundException {
        float f;
        int iDip2Px;
        long diggCount;
        String aid;
        String desc;
        Object obj;
        String str;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.l = data;
        Aweme aweme4 = data.getAweme();
        if (aweme4 == null) {
            return;
        }
        this.s = map;
        this.r = itemMobParam;
        this.u = new C0Y79(itemMobParam, this.s, i);
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam2 = this.r;
        ItemMobParam itemMobParam3 = null;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        itemMobParam2.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(NitaOptAB.OPEN_ALL));
        c878160YQh.LIZ(itemMobParam2);
        C0Y77 c0y77 = this.f2522t;
        Map<String, ? extends Object> map2 = this.s;
        c0y77.getClass();
        c0y77.f = awemeList;
        c0y77.d = map2;
        c0y77.e = itemMobParam;
        c0y77.g = data;
        c0y77.h = i2;
        c0y77.i = new C0Y79(itemMobParam, map2, i);
        SearchVideoDataProvider searchVideoDataProviderT0 = T0();
        if (searchVideoDataProviderT0 != null) {
            searchVideoDataProviderT0.A = i;
        }
        SearchVideoDataProvider searchVideoDataProviderT02 = T0();
        if (searchVideoDataProviderT02 != null) {
            searchVideoDataProviderT02.x = itemMobParam;
        }
        SearchVideoDataProvider searchVideoDataProviderT03 = T0();
        if (searchVideoDataProviderT03 != null) {
            searchVideoDataProviderT03.LJIIIZ(q2().LIZ());
        }
        C0Y82 c0y82LLJL = LLJL();
        if (c0y82LLJL != null) {
            c0y82LLJL.l = getAdapterPosition();
        }
        this.n.bind(aweme4);
        Context context = this.itemView.getContext();
        if (z) {
            f = 16.0f;
        } else {
            f = 8.0f;
        }
        int iDip2Px2 = (int) UIUtils.dip2Px(context, f);
        float screenWidth = UIUtils.getScreenWidth(context);
        if (screenWidth > UIUtils.dip2Px(context, 375.0f)) {
            iDip2Px = (int) (screenWidth * 0.53333336f);
        } else {
            iDip2Px = (int) UIUtils.dip2Px(context, 200.0f);
        }
        int i3 = (int) (iDip2Px * 1.7777778f);
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = iDip2Px;
        marginLayoutParams.height = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, marginLayoutParams);
        this.o.getLayoutParams().width = iDip2Px;
        this.o.getLayoutParams().height = i3;
        ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.rightMargin = iDip2Px2;
        marginLayoutParams2.width = iDip2Px;
        marginLayoutParams2.height = i3;
        C872590Y4w c872590Y4w = (C872590Y4w) LJJJJL();
        if (c872590Y4w != null) {
            c872590Y4w.c = this.f2522t;
        }
        DmtTextView dmtTextView = this.p;
        SearchHorizontalData searchHorizontalData = this.l;
        if (searchHorizontalData != null && (aweme3 = searchHorizontalData.getAweme()) != null && (statistics = aweme3.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        dmtTextView.setText(C865630Xqo.LIZ(diggCount));
        Drawable drawable = this.itemView.getResources().getDrawable(R.drawable.__res_0x7f085656);
        drawable.setBounds(0, (int) UIUtils.dip2Px(this.f2521m, 0.5f), (int) UIUtils.dip2Px(this.f2521m, 15.0f), (int) UIUtils.dip2Px(this.f2521m, 15.5f));
        this.p.setCompoundDrawables(drawable, null, null, null);
        String strLIZJ = C207520162h.LIZJ(aweme4.getCreateTime() * 1000, this.f2521m);
        this.q.setVisibility(0);
        this.q.setText(strLIZJ);
        h2(aweme4, this.o, aweme4.getVideo(), "SearchChallengeHorizontalViewHolder");
        i2(aweme4);
        ItemMobParam itemMobParam4 = this.r;
        if (itemMobParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam4 = null;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam4);
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(q2().LIZ.LJIIZILJ));
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(q2().LIZJ));
        SearchHorizontalData searchHorizontalData2 = this.l;
        if (searchHorizontalData2 != null && (aweme2 = searchHorizontalData2.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        searchResultShowMobEventLIZJ.LJLLILLLL(aid);
        q2().getClass();
        searchResultShowMobEventLIZJ.LJLLJ(UGCMonitor.TYPE_VIDEO);
        searchResultShowMobEventLIZJ.LJLI(q2().LIZ());
        SearchHorizontalData searchHorizontalData3 = this.l;
        if (searchHorizontalData3 != null && (aweme = searchHorizontalData3.getAweme()) != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        searchResultShowMobEventLIZJ.LJLJLJ(desc);
        Map<String, Object> map3 = q2().LIZIZ;
        if (map3 != null) {
            obj = map3.get("card_type");
        } else {
            obj = null;
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        searchResultShowMobEventLIZJ.LJLJLLL(str);
        ItemMobParam itemMobParam5 = this.r;
        if (itemMobParam5 != null) {
            itemMobParam3 = itemMobParam5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
        }
        searchResultShowMobEventLIZJ.appendExtraParams(itemMobParam3.LJJIIJZLJL);
        searchResultShowMobEventLIZJ.post();
    }
}
