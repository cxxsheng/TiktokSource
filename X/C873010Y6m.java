package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Y6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C873010Y6m extends SearchMultiVideoItemViewHolder {
    public final View k;
    public final C0B3T l;

    /* renamed from: m, reason: collision with root package name */
    public SearchHorizontalData f2511m;
    public final SearchVideoView n;
    public final LinearGradientDraweeView o;
    public ItemMobParam p;
    public Map<String, ? extends Object> q;
    public final ViewOnClickListenerC872990Y6k r;
    public C873000Y6l s;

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

    @Subscribe
    public final void onVideoStatusEventChange(C871930Y2i c871930Y2i) {
        SearchVideoDataProvider searchVideoDataProviderT0;
        p pVarLIZJ;
        Aweme aweme;
        if (c871930Y2i != null && c871930Y2i.LIZJ == 4) {
            SearchHorizontalData searchHorizontalData = this.f2511m;
            String aid = null;
            if (searchHorizontalData != null && searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.f2511m;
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
    public C873010Y6m(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager, C0B3T lynxCallback) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.k = parent;
        this.l = lynxCallback;
        Context context = itemView.getContext();
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.n = searchVideoView;
        this.o = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        Intrinsics.checkNotNullExpressionValue(context, "context");
        T0();
        this.r = new ViewOnClickListenerC872990Y6k(context, c0y8u, mContainerStatusProvider, lynxCallback);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        EventBusWrapper.register(this);
    }

    public void p2(SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2, List<? extends Aweme> awemeList) {
        float f;
        int iDip2Px;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.f2511m = data;
        Aweme aweme = data.getAweme();
        if (aweme == null) {
            return;
        }
        this.q = map;
        this.p = itemMobParam;
        this.s = new C873000Y6l(itemMobParam, this.q, i);
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam2 = this.p;
        C873000Y6l c873000Y6l = null;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        itemMobParam2.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(128));
        c878160YQh.LIZ(itemMobParam2);
        ViewOnClickListenerC872990Y6k viewOnClickListenerC872990Y6k = this.r;
        Map<String, ? extends Object> map2 = this.q;
        viewOnClickListenerC872990Y6k.getClass();
        viewOnClickListenerC872990Y6k.g = awemeList;
        viewOnClickListenerC872990Y6k.e = map2;
        viewOnClickListenerC872990Y6k.f = itemMobParam;
        viewOnClickListenerC872990Y6k.h = data;
        viewOnClickListenerC872990Y6k.i = i2;
        viewOnClickListenerC872990Y6k.j = new C873000Y6l(itemMobParam, map2, i);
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
            C873000Y6l c873000Y6l2 = this.s;
            if (c873000Y6l2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
                c873000Y6l2 = null;
            }
            searchVideoDataProviderT03.LJIIIZ(c873000Y6l2.LIZ.LJIL.invoke(null));
        }
        C0Y82 c0y82LLJL = LLJL();
        if (c0y82LLJL != null) {
            c0y82LLJL.l = getAdapterPosition();
        }
        this.n.bind(aweme);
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
            c872590Y4w.c = this.r;
        }
        h2(aweme, this.o, aweme.getVideo(), "SearchSimpleHorizontalHolder");
        i2(aweme);
        C0B3T c0b3t = this.l;
        Pair[] pairArr = new Pair[2];
        C873000Y6l c873000Y6l3 = this.s;
        if (c873000Y6l3 != null) {
            c873000Y6l = c873000Y6l3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
        }
        pairArr[0] = TuplesKt.to("index", Integer.valueOf(c873000Y6l.LIZJ));
        pairArr[1] = TuplesKt.to("type", UGCMonitor.TYPE_VIDEO);
        c0b3t.LIZ("displayCellWithIndex", MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
