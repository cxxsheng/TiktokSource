package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.SearchSpotInfo;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y7O, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7O extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int C = 0;
    public List<? extends Aweme> A;
    public final C0Y7Q B;
    public final InterfaceC872300Y3t k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2530m;
    public final C0B3T n;
    public final SearchVideoView o;
    public final LinearGradientDraweeView p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f2531t;
    public final Context u;
    public Map<String, ? extends Object> v;
    public SearchHorizontalData w;
    public ItemMobParam x;
    public final ViewOnClickListenerC873160Y7b y;
    public C0Y7P z;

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

    @Subscribe
    public final void onVideoStatusEventChange(C871930Y2i c871930Y2i) {
        SearchVideoDataProvider searchVideoDataProviderT0;
        p pVarLIZJ;
        Aweme aweme;
        if (c871930Y2i != null && c871930Y2i.LIZJ == 4) {
            SearchHorizontalData searchHorizontalData = this.w;
            String aid = null;
            if (searchHorizontalData != null && searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.w;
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
    public C0Y7O(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager, C0B3T lynxCallback) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.k = mContainerStatusProvider;
        this.l = mPlayVideoObserver;
        this.f2530m = parent;
        this.n = lynxCallback;
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.o = searchVideoView;
        this.p = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa__res_0x7f0a5ff4);
        this.r = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_3);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zkr);
        this.f2531t = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zzq);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.u = context;
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        this.y = new ViewOnClickListenerC873160Y7b(context, c0y8u, mContainerStatusProvider, lynxCallback, itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        EventBusWrapper.register(this);
        IHotSpotFeedService.Companion.getClass();
        IHotSpotFeedService iHotSpotFeedService = C1331610keC.LIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.B = iHotSpotFeedService.createHotSpotDogTagView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    public final void p2(String docId, SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2, List<? extends Aweme> awemeList) {
        float f;
        int iDip2Px;
        long hotValue;
        Long lValueOf;
        Integer numValueOf;
        String header;
        SearchSpotInfo hotspot;
        String badgeHeader;
        C0Y7Q c0y7q;
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.v = map;
        this.w = data;
        this.x = itemMobParam;
        this.A = awemeList;
        Map<String, ? extends Object> map2 = this.v;
        data.getAweme();
        this.z = new C0Y7P(itemMobParam, map2);
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam2 = this.x;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        C0Y7P c0y7p = this.z;
        if (c0y7p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7p = null;
        }
        String str = "";
        if (!TextUtils.isEmpty(c0y7p.LIZJ)) {
            try {
                String str2 = c0y7p.LIZJ;
                Intrinsics.checkNotNull(str2);
                String strOptString = new JSONObject(str2).optString("impr_id", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                str = strOptString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.oly.sea198", "imp3id", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        itemMobParam2.LJIIZILJ(str);
        itemMobParam2.LJIL = new ALambdaS905S0100000_21(this, 247);
        itemMobParam2.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(448));
        c878160YQh.LIZ(itemMobParam2);
        ViewOnClickListenerC873160Y7b viewOnClickListenerC873160Y7b = this.y;
        Map<String, ? extends Object> map3 = this.v;
        viewOnClickListenerC873160Y7b.getClass();
        viewOnClickListenerC873160Y7b.f = map3;
        viewOnClickListenerC873160Y7b.g = itemMobParam;
        viewOnClickListenerC873160Y7b.h = data;
        viewOnClickListenerC873160Y7b.i = i2;
        viewOnClickListenerC873160Y7b.j = i;
        data.getAweme();
        viewOnClickListenerC873160Y7b.l = new C0Y7P(itemMobParam, map3);
        viewOnClickListenerC873160Y7b.f2535m = awemeList;
        viewOnClickListenerC873160Y7b.n = data.getHotspot();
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
            SearchVideoView searchVideoView = this.o;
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
        int i3 = (int) (iDip2Px * 1.6f);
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
            c872590Y4w.c = this.y;
        }
        if (data.getAweme() != null) {
            Aweme aweme2 = data.getAweme();
            Intrinsics.checkNotNull(aweme2);
            LinearGradientDraweeView linearGradientDraweeView = this.p;
            Aweme aweme3 = data.getAweme();
            Intrinsics.checkNotNull(aweme3);
            h2(aweme2, linearGradientDraweeView, aweme3.getVideo(), "SearchGameHorizontalVideoViewHolder");
            DmtTextView dmtTextView = this.q;
            SearchSpotInfo hotspot2 = data.getHotspot();
            if (hotspot2 != null) {
                hotValue = hotspot2.getHotValue();
            } else {
                hotValue = 0;
            }
            dmtTextView.setText(C865630Xqo.LIZ(hotValue));
            DmtTextView dmtTextView2 = this.r;
            Context context2 = this.u;
            Aweme aweme4 = data.getAweme();
            Intrinsics.checkNotNull(aweme4);
            dmtTextView2.setText(C207520162h.LIZJ(aweme4.getCreateTime() * 1000, context2));
            DmtTextView dmtTextView3 = this.s;
            SearchSpotInfo hotspot3 = data.getHotspot();
            Intrinsics.checkNotNull(hotspot3);
            dmtTextView3.setText(hotspot3.getSentence());
            try {
                SearchSpotInfo hotspot4 = data.getHotspot();
                if (hotspot4 != null) {
                    numValueOf = Integer.valueOf(hotspot4.getRank());
                } else {
                    numValueOf = null;
                }
                SearchSpotInfo hotspot5 = data.getHotspot();
                if (hotspot5 != null) {
                    header = hotspot5.getHeader();
                } else {
                    header = null;
                }
                if (numValueOf != null) {
                    if (new IntRange(0, 10).contains(numValueOf.intValue())) {
                        C0Y7Q c0y7q2 = this.B;
                        if (c0y7q2 != null) {
                            c0y7q2.LLIZLLLIL(numValueOf.intValue(), false, "", Boolean.TRUE);
                        }
                    } else if (header != null && (hotspot = data.getHotspot()) != null && (badgeHeader = hotspot.getBadgeHeader()) != null && (c0y7q = this.B) != null) {
                        c0y7q.LLIZLLLIL(-1, false, badgeHeader, Boolean.FALSE);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xs.oly.sea298", "bihottag", "java/lang/Exception", ProfileManager.VERSION);
            }
            DmtTextView dmtTextView4 = this.f2531t;
            SearchSpotInfo hotspot6 = data.getHotspot();
            if (hotspot6 != null && Long.valueOf(hotspot6.getVideoCount()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                SearchSpotInfo hotspot7 = data.getHotspot();
                if (hotspot7 != null) {
                    lValueOf = Long.valueOf(hotspot7.getVideoCount());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append("个视频");
                dmtTextView4.setText(StringBuilderCache.release(sb));
            }
            this.n.LIZ("displayCellWithIndex", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(getPosition())), TuplesKt.to("type", UGCMonitor.TYPE_VIDEO)));
        }
    }
}
