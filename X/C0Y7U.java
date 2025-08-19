package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchCityCollection;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Y7U, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7U extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int w = 0;
    public final InterfaceC872300Y3t k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2532m;
    public final SearchVideoView n;
    public final LinearGradientDraweeView o;
    public final TextView p;
    public final TextView q;
    public Map<String, ? extends Object> r;
    public SearchHorizontalData s;

    /* renamed from: t, reason: collision with root package name */
    public ItemMobParam f2533t;
    public final C0Y7W u;
    public C0Y7V v;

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

    public final C0Y7V q2() {
        C0Y7V c0y7v = this.v;
        if (c0y7v != null) {
            return c0y7v;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
        return null;
    }

    @Subscribe
    public final void onVideoStatusEventChange(C871930Y2i c871930Y2i) {
        if (c871930Y2i != null && c871930Y2i.LIZJ == 4) {
            SearchHorizontalData searchHorizontalData = this.s;
            Intrinsics.checkNotNull(searchHorizontalData);
            if (searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.s;
                Intrinsics.checkNotNull(searchHorizontalData2);
                Aweme aweme = searchHorizontalData2.getAweme();
                Intrinsics.checkNotNull(aweme);
                if (TextUtils.equals(aweme.getAid(), c871930Y2i.LJFF)) {
                    SearchVideoDataProvider searchVideoDataProviderT0 = T0();
                    Intrinsics.checkNotNull(searchVideoDataProviderT0);
                    p pVarLIZJ = searchVideoDataProviderT0.LIZJ();
                    Intrinsics.checkNotNull(pVarLIZJ);
                    pVarLIZJ.LIZLLL = -1L;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y7U(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.k = mContainerStatusProvider;
        this.l = mPlayVideoObserver;
        this.f2532m = parent;
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.n = searchVideoView;
        this.o = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d70);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d7y);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        this.u = new C0Y7W(context, T0(), c0y8u, mContainerStatusProvider);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        EventBusWrapper.register(this);
    }

    public final void p2(String docId, SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2) {
        String str;
        String str2;
        float f;
        float fDip2Px;
        Video video;
        String countDisplay;
        String name;
        String collectionId;
        String str3;
        SearchCityCollection cityCollection;
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.r = map;
        this.s = data;
        this.f2533t = itemMobParam;
        this.v = new C0Y7V(itemMobParam, this.r, i);
        ItemMobParam itemMobParam2 = this.f2533t;
        Object obj = null;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        String strLIZ = q2().LIZ();
        itemMobParam2.getClass();
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        itemMobParam2.LJJIIZI = strLIZ;
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam3 = this.f2533t;
        if (itemMobParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam3 = null;
        }
        Map<String, String> map2 = q2().LIZ.LJJIIJZLJL;
        String str4 = "";
        if (map2 == null || (str = map2.get("enter_from")) == null) {
            str = "";
        }
        itemMobParam3.getClass();
        itemMobParam3.LJII = str;
        Map<String, String> map3 = q2().LIZ.LJJIIJZLJL;
        if (map3 == null || (str2 = map3.get("search_id")) == null) {
            str2 = "";
        }
        itemMobParam3.LJIIL = str2;
        itemMobParam3.LJIL = new ALambdaS905S0100000_21(this, 226);
        itemMobParam3.LJIIJJI(AFLambdaS362S0000000_9.get$arr$(575));
        AFLambdaS353S0000000_1 provider = AFLambdaS353S0000000_1.get$arr$(443);
        Intrinsics.checkNotNullParameter(provider, "provider");
        itemMobParam3.LJJII = provider;
        AFLambdaS365S0000000_12 provider2 = AFLambdaS365S0000000_12.get$arr$(914);
        Intrinsics.checkNotNullParameter(provider2, "provider");
        itemMobParam3.LJJIII = provider2;
        c878160YQh.LIZ(itemMobParam3);
        Aweme aweme = data.getAweme();
        C0Y7W c0y7w = this.u;
        Map<String, ? extends Object> map4 = this.r;
        c0y7w.getClass();
        c0y7w.e = map4;
        c0y7w.f = itemMobParam;
        c0y7w.g = data;
        c0y7w.h = i2;
        c0y7w.j = new C0Y7V(itemMobParam, map4, i);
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
        SearchVideoView searchVideoView = this.n;
        Aweme aweme2 = data.getAweme();
        Intrinsics.checkNotNull(aweme2);
        searchVideoView.bind(aweme2);
        Context context = this.itemView.getContext();
        if (z) {
            f = 16.0f;
        } else {
            f = 8.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, f);
        float screenWidth = UIUtils.getScreenWidth(context);
        if (screenWidth > UIUtils.dip2Px(context, 375.0f)) {
            fDip2Px = screenWidth * 0.53333336f;
        } else {
            fDip2Px = UIUtils.dip2Px(context, 200.0f);
        }
        int i3 = (int) fDip2Px;
        int iDip2Px2 = ((int) (i3 * 1.7777778f)) - ((int) UIUtils.dip2Px(context, 52.0f));
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = i3;
        marginLayoutParams.height = iDip2Px2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, marginLayoutParams);
        this.o.getLayoutParams().width = i3;
        this.o.getLayoutParams().height = iDip2Px2;
        ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.rightMargin = iDip2Px;
        marginLayoutParams2.width = i3;
        C872590Y4w c872590Y4w = (C872590Y4w) LJJJJL();
        if (c872590Y4w != null) {
            c872590Y4w.c = this.u;
        }
        Aweme aweme3 = data.getAweme();
        if (aweme3 != null) {
            video = aweme3.getVideo();
        } else {
            video = null;
        }
        if (aweme != null) {
            h2(aweme, this.o, video, "SearchCityHorizontalVideoViewHolder");
        }
        TextView textView = this.p;
        SearchCityCollection cityCollection2 = data.getCityCollection();
        if (cityCollection2 != null) {
            countDisplay = cityCollection2.getCountDisplay();
        } else {
            countDisplay = null;
        }
        textView.setText(countDisplay);
        TextView textView2 = this.q;
        SearchCityCollection cityCollection3 = data.getCityCollection();
        if (cityCollection3 != null) {
            name = cityCollection3.getName();
        } else {
            name = null;
        }
        textView2.setText(name);
        ItemMobParam itemMobParam4 = this.f2533t;
        if (itemMobParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam4 = null;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam4);
        searchResultShowMobEventLIZJ.LJZ(q2().LIZ());
        q2().getClass();
        searchResultShowMobEventLIZJ.LJLLJ("city_feature");
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(q2().LIZ.LJIIZILJ));
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(q2().LIZJ));
        SearchHorizontalData searchHorizontalData = this.s;
        if (searchHorizontalData == null || (cityCollection = searchHorizontalData.getCityCollection()) == null || (collectionId = cityCollection.getCollectionId()) == null) {
            collectionId = "";
        }
        searchResultShowMobEventLIZJ.LJLLILLLL(collectionId);
        searchResultShowMobEventLIZJ.LJLI(q2().LIZIZ());
        ItemMobParam itemMobParam5 = this.f2533t;
        if (itemMobParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam5 = null;
        }
        searchResultShowMobEventLIZJ.appendExtraParams(itemMobParam5.LJJIIJZLJL);
        SearchResultShowMobEvent searchResultShowMobEvent = searchResultShowMobEventLIZJ;
        Map<String, Object> map5 = q2().LJ;
        if (map5 != null) {
            obj = map5.get("impr_id");
        }
        if ((obj instanceof String) && (str3 = (String) obj) != null) {
            str4 = str3;
        }
        searchResultShowMobEvent.LJJLIIIJ(str4);
        searchResultShowMobEvent.post();
    }
}
