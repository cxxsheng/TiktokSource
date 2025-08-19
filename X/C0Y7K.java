package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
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
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Y7K, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7K extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int y = 0;
    public final InterfaceC872300Y3t k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2528m;
    public final SearchVideoView n;
    public final LinearGradientDraweeView o;
    public final DmtTextView p;
    public final DmtTextView q;
    public final Context r;
    public Map<String, ? extends Object> s;

    /* renamed from: t, reason: collision with root package name */
    public SearchHorizontalData f2529t;
    public ItemMobParam u;
    public final C0Y7L v;
    public C0Y7M w;
    public List<? extends Aweme> x;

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

    public final C0Y7M q2() {
        C0Y7M c0y7m = this.w;
        if (c0y7m != null) {
            return c0y7m;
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
            SearchHorizontalData searchHorizontalData = this.f2529t;
            String aid = null;
            if (searchHorizontalData != null && searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.f2529t;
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
    public C0Y7K(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.k = mContainerStatusProvider;
        this.l = mPlayVideoObserver;
        this.f2528m = parent;
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.n = searchVideoView;
        this.o = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa__res_0x7f0a5ff4);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_3);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.r = context;
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        T0();
        this.v = new C0Y7L(context, c0y8u, mContainerStatusProvider);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        EventBusWrapper.register(this);
    }

    public final void p2(String docId, SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2, List<? extends Aweme> awemeList) {
        float f;
        int iDip2Px;
        Long lValueOf;
        Object obj;
        int iFloatValue;
        String aid;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.s = map;
        this.f2529t = data;
        this.u = itemMobParam;
        this.x = awemeList;
        this.w = new C0Y7M(itemMobParam, this.s, i, data.getAweme());
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam2 = this.u;
        String str = null;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        itemMobParam2.LJIIZILJ(q2().LIZ());
        itemMobParam2.LJIL = new ALambdaS905S0100000_21(this, 232);
        itemMobParam2.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(446));
        c878160YQh.LIZ(itemMobParam2);
        C0Y7L c0y7l = this.v;
        Map<String, ? extends Object> map2 = this.s;
        c0y7l.getClass();
        c0y7l.d = map2;
        c0y7l.e = itemMobParam;
        c0y7l.f = data;
        c0y7l.g = i2;
        c0y7l.i = new C0Y7M(itemMobParam, map2, i, data.getAweme());
        c0y7l.j = awemeList;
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
            searchVideoDataProviderT03.LJIIIZ(docId);
        }
        C0Y82 c0y82LLJL = LLJL();
        if (c0y82LLJL != null) {
            c0y82LLJL.l = getAdapterPosition();
        }
        if (data.getAweme() != null) {
            SearchVideoView searchVideoView = this.n;
            Aweme aweme = data.getAweme();
            Intrinsics.checkNotNull(aweme);
            searchVideoView.bind(aweme);
        }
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
        Object parent = this.n.getParent();
        if (parent != null) {
            View view = (View) parent;
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            layoutParams3.width = iDip2Px;
            layoutParams3.height = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
        }
        C872590Y4w c872590Y4w = (C872590Y4w) LJJJJL();
        if (c872590Y4w != null) {
            c872590Y4w.c = this.v;
        }
        if (data.getAweme() != null) {
            Aweme aweme2 = data.getAweme();
            Intrinsics.checkNotNull(aweme2);
            LinearGradientDraweeView linearGradientDraweeView = this.o;
            Aweme aweme3 = data.getAweme();
            Intrinsics.checkNotNull(aweme3);
            h2(aweme2, linearGradientDraweeView, aweme3.getVideo(), "SearchGameHorizontalVideoViewHolder");
            DmtTextView dmtTextView = this.p;
            Aweme aweme4 = data.getAweme();
            Intrinsics.checkNotNull(aweme4);
            AwemeStatistics statistics = aweme4.getStatistics();
            if (statistics != null) {
                lValueOf = Long.valueOf(statistics.getDiggCount());
            } else {
                lValueOf = null;
            }
            dmtTextView.setText(C865630Xqo.LIZ(C0G0D.LJII(lValueOf)));
            DmtTextView dmtTextView2 = this.q;
            Context context2 = this.r;
            Aweme aweme5 = data.getAweme();
            Intrinsics.checkNotNull(aweme5);
            dmtTextView2.setText(C207520162h.LIZJ(aweme5.getCreateTime() * 1000, context2));
            ItemMobParam itemMobParam3 = this.u;
            if (itemMobParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                itemMobParam3 = null;
            }
            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam3);
            searchResultShowMobEventLIZJ.LJJLIIIJL(q2().LIZJ());
            searchResultShowMobEventLIZJ.LJJLIIIJ(q2().LIZ());
            searchResultShowMobEventLIZJ.LJJLL(q2().LIZ());
            searchResultShowMobEventLIZJ.LJLI(q2().LIZLLL());
            Map<String, Object> map3 = q2().LIZIZ;
            if (map3 != null) {
                obj = map3.get("search_keyword");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            }
            String str2 = "";
            if (str == null) {
                str = "";
            }
            searchResultShowMobEventLIZJ.LJJZ(str);
            String str3 = q2().LIZ.LJJIIJZLJL.get("rank");
            if (str3 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str3)) != null) {
                iFloatValue = (int) floatOrNull.floatValue();
            } else {
                iFloatValue = -1;
            }
            searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(iFloatValue));
            String str4 = q2().LIZ.LJJIIJZLJL.get("enter_from");
            if (str4 == null) {
                str4 = "general_search";
            }
            searchResultShowMobEventLIZJ.LJJIJIIJI(str4);
            String str5 = q2().LIZ.LJJIIJZLJL.get("token_type");
            if (str5 == null) {
                str5 = "";
            }
            searchResultShowMobEventLIZJ.LJZ(str5);
            searchResultShowMobEventLIZJ.LJLLI(q2().LIZIZ().toString());
            Aweme aweme6 = q2().LIZLLL;
            if (aweme6 != null && (aid = aweme6.getAid()) != null) {
                str2 = aid;
            }
            searchResultShowMobEventLIZJ.LJLLILLLL(str2);
            searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(q2().LIZJ));
            searchResultShowMobEventLIZJ.post();
        }
    }
}
