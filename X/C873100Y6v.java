package X;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Y6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873100Y6v extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int x = 0;
    public final InterfaceC872300Y3t k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2515m;
    public final C0Y8U n;
    public final SearchVideoView o;
    public final LinearGradientDraweeView p;
    public final TextView q;
    public final Context r;
    public Map<String, ? extends Object> s;

    /* renamed from: t, reason: collision with root package name */
    public SearchHorizontalData f2516t;
    public ItemMobParam u;
    public final ViewOnClickListenerC873110Y6w v;
    public C873120Y6x w;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final ImageView j2() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final SearchVideoView l2() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder, X.InterfaceC872110Y3a
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final C873120Y6x q2() {
        C873120Y6x c873120Y6x = this.w;
        if (c873120Y6x != null) {
            return c873120Y6x;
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
            SearchHorizontalData searchHorizontalData = this.f2516t;
            String aid = null;
            if (searchHorizontalData != null && searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.f2516t;
                if (searchHorizontalData2 != null && (aweme = searchHorizontalData2.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (TextUtils.equals(aid, c871930Y2i.LJFF) && (searchVideoDataProviderT0 = T0()) != null && (pVarLIZJ = searchVideoDataProviderT0.LIZJ()) != null) {
                    pVarLIZJ.LIZLLL = -1L;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final void m2(String clickStatus) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(clickStatus, "clickStatus");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(C1184410gom.LIZ(itemView));
        q2().getClass();
        searchResultClickMobEventLIZIZ.LJLLJ(UGCMonitor.TYPE_VIDEO);
        searchResultClickMobEventLIZIZ.LJLJL(Integer.valueOf(q2().LIZJ));
        SearchHorizontalData searchHorizontalData = this.f2516t;
        ItemMobParam itemMobParam = null;
        if (searchHorizontalData != null && (aweme = searchHorizontalData.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEventLIZIZ.LJLLILLLL(aid);
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", clickStatus);
        ItemMobParam itemMobParam2 = this.u;
        if (itemMobParam2 != null) {
            itemMobParam = itemMobParam2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
        }
        searchResultClickMobEventLIZIZ.appendExtraParams(itemMobParam.LJJIIJZLJL);
        searchResultClickMobEventLIZIZ.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C873100Y6v(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver, c0y8u);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.k = mContainerStatusProvider;
        this.l = mPlayVideoObserver;
        this.f2515m = parent;
        this.n = c0y8u;
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.o = searchVideoView;
        this.p = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa__res_0x7f0a5ff4);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.r = context;
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        T0();
        this.v = new ViewOnClickListenerC873110Y6w(context, c0y8u, mContainerStatusProvider);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        searchVideoView.setIvPlay(this.f);
        searchVideoView.setIvPause(this.g);
        searchVideoView.setIvLoading(this.h);
        searchVideoView.setNeedPlayButton(true);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y6y
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC872040Y2t core = this.a.o.getCore();
                if (core != null) {
                    SearchMediaCenter.LIZ.LJIILJJIL(core);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC872040Y2t core = this.a.o.getCore();
                if (core != null) {
                    SearchMediaCenter.LIZ.LJIJ(core);
                }
            }
        });
        EventBusWrapper.register(this);
    }

    public final void p2(String docId, List<SearchHorizontalData> dataList, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2) throws Resources.NotFoundException {
        Aweme aweme;
        float f;
        int iDip2Px;
        Video video;
        long diggCount;
        String aid;
        String str;
        Aweme aweme2;
        Aweme aweme3;
        AwemeStatistics statistics;
        Aweme aweme4;
        Aweme aweme5;
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.s = map;
        this.f2516t = dataList.get(i);
        this.u = itemMobParam;
        this.w = new C873120Y6x(itemMobParam, this.s, i);
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam2 = this.u;
        Object obj = null;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        itemMobParam2.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(447));
        c878160YQh.LIZ(itemMobParam2);
        ViewOnClickListenerC873110Y6w viewOnClickListenerC873110Y6w = this.v;
        Map<String, ? extends Object> map2 = this.s;
        viewOnClickListenerC873110Y6w.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            Aweme aweme6 = ((SearchHorizontalData) it.next()).getAweme();
            if (aweme6 != null) {
                arrayList.add(aweme6);
            }
        }
        viewOnClickListenerC873110Y6w.f = arrayList;
        viewOnClickListenerC873110Y6w.d = map2;
        viewOnClickListenerC873110Y6w.e = itemMobParam;
        viewOnClickListenerC873110Y6w.g = dataList.get(i);
        viewOnClickListenerC873110Y6w.h = i2;
        viewOnClickListenerC873110Y6w.i = new C873120Y6x(itemMobParam, map2, i);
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
        SearchVideoView searchVideoView = this.o;
        SearchHorizontalData searchHorizontalData = this.f2516t;
        if (searchHorizontalData != null) {
            aweme = searchHorizontalData.getAweme();
        } else {
            aweme = null;
        }
        Intrinsics.checkNotNull(aweme);
        searchVideoView.bind(aweme);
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
        ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = iDip2Px;
        marginLayoutParams.height = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, marginLayoutParams);
        this.p.getLayoutParams().width = iDip2Px;
        this.p.getLayoutParams().height = i3;
        ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.rightMargin = iDip2Px2;
        marginLayoutParams2.width = iDip2Px;
        C872590Y4w c872590Y4w = (C872590Y4w) LJJJJL();
        if (c872590Y4w != null) {
            c872590Y4w.c = this.v;
        }
        SearchHorizontalData searchHorizontalData2 = this.f2516t;
        if (searchHorizontalData2 != null && (aweme5 = searchHorizontalData2.getAweme()) != null) {
            video = aweme5.getVideo();
        } else {
            video = null;
        }
        SearchHorizontalData searchHorizontalData3 = this.f2516t;
        if (searchHorizontalData3 != null && (aweme4 = searchHorizontalData3.getAweme()) != null) {
            h2(aweme4, this.p, video, "SearchMusicHorizontalVideoViewHolder");
        }
        TextView textView = this.q;
        SearchHorizontalData searchHorizontalData4 = this.f2516t;
        if (searchHorizontalData4 != null && (aweme3 = searchHorizontalData4.getAweme()) != null && (statistics = aweme3.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        textView.setText(C865630Xqo.LIZ(diggCount));
        Drawable drawable = this.itemView.getResources().getDrawable(R.drawable.__res_0x7f085656);
        drawable.setBounds(0, (int) UIUtils.dip2Px(this.r, 0.5f), (int) UIUtils.dip2Px(this.r, 15.0f), (int) UIUtils.dip2Px(this.r, 15.5f));
        this.q.setCompoundDrawables(drawable, null, null, null);
        ImageView imageView = this.f;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS58S0100000_21(this, 17));
        }
        ImageView imageView2 = this.g;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS58S0100000_21(this, 18));
        }
        ItemMobParam itemMobParam3 = this.u;
        if (itemMobParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam3 = null;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam3);
        q2().getClass();
        searchResultShowMobEventLIZJ.LJLLJ(UGCMonitor.TYPE_VIDEO);
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(q2().LIZ.LJIIZILJ));
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(q2().LIZJ));
        SearchHorizontalData searchHorizontalData5 = this.f2516t;
        if (searchHorizontalData5 != null && (aweme2 = searchHorizontalData5.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        searchResultShowMobEventLIZJ.LJLLILLLL(aid);
        searchResultShowMobEventLIZJ.LJLI(q2().LIZ.LJIL.invoke(null));
        ItemMobParam itemMobParam4 = this.u;
        if (itemMobParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam4 = null;
        }
        searchResultShowMobEventLIZJ.appendExtraParams(itemMobParam4.LJJIIJZLJL);
        SearchResultShowMobEvent searchResultShowMobEvent = searchResultShowMobEventLIZJ;
        Map<String, Object> map3 = q2().LIZLLL;
        if (map3 != null) {
            obj = map3.get("impr_id");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        searchResultShowMobEvent.LJJLIIIJ(str);
        searchResultShowMobEvent.LJLLI(ProfileManager.VERSION);
        searchResultShowMobEvent.post();
    }
}
