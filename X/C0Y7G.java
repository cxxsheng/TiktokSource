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
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y7G, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7G extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int B = 0;
    public List<? extends Aweme> A;
    public final InterfaceC872300Y3t k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2526m;
    public final C0B3T n;
    public final SearchVideoView o;
    public final LinearGradientDraweeView p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f2527t;
    public final Context u;
    public Map<String, ? extends Object> v;
    public SearchHorizontalData w;
    public ItemMobParam x;
    public final C0Y7I y;
    public C0Y7H z;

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
    public C0Y7G(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager, C0B3T lynxCallback) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.k = mContainerStatusProvider;
        this.l = mPlayVideoObserver;
        this.f2526m = parent;
        this.n = lynxCallback;
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.o = searchVideoView;
        this.p = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa__res_0x7f0a5ff4);
        this.r = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_3);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zzq);
        this.f2527t = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zkr);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.u = context;
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        this.y = new C0Y7I(context, c0y8u, mContainerStatusProvider, lynxCallback);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        EventBusWrapper.register(this);
    }

    public final void p2(String docId, SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2, List<? extends Aweme> awemeList) {
        String strOptString;
        float f;
        int iDip2Px;
        Long lValueOf;
        String desc;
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
        this.z = new C0Y7H(itemMobParam, map2);
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam2 = this.x;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        C0Y7H c0y7h = this.z;
        if (c0y7h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7h = null;
        }
        if (TextUtils.isEmpty(c0y7h.LIZJ)) {
            strOptString = "";
        } else {
            try {
                String str = c0y7h.LIZJ;
                Intrinsics.checkNotNull(str);
                strOptString = new JSONObject(str).optString("impr_id", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.oly1.sea176", "imp3id", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        itemMobParam2.LJIIZILJ(strOptString);
        itemMobParam2.LJIL = new ALambdaS905S0100000_21(this, 248);
        itemMobParam2.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(449));
        c878160YQh.LIZ(itemMobParam2);
        C0Y7I c0y7i = this.y;
        Map<String, ? extends Object> map3 = this.v;
        c0y7i.getClass();
        c0y7i.e = map3;
        c0y7i.f = itemMobParam;
        c0y7i.g = data;
        c0y7i.h = i2;
        c0y7i.i = i;
        data.getAweme();
        c0y7i.k = new C0Y7H(itemMobParam, map3);
        c0y7i.l = awemeList;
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
            Aweme aweme4 = data.getAweme();
            Intrinsics.checkNotNull(aweme4);
            AwemeStatistics statistics = aweme4.getStatistics();
            if (statistics != null) {
                lValueOf = Long.valueOf(statistics.getDiggCount());
            } else {
                lValueOf = null;
            }
            dmtTextView.setText(C865630Xqo.LIZ(C0G0D.LJII(lValueOf)));
            DmtTextView dmtTextView2 = this.r;
            Context context2 = this.u;
            Aweme aweme5 = data.getAweme();
            Intrinsics.checkNotNull(aweme5);
            dmtTextView2.setText(C207520162h.LIZJ(aweme5.getCreateTime() * 1000, context2));
            if (data.getAwemeTag() != null) {
                String awemeTag = data.getAwemeTag();
                Intrinsics.checkNotNull(awemeTag, "null cannot be cast to non-null type kotlin.String");
                if (!awemeTag.equals("")) {
                    this.s.setText(data.getAwemeTag());
                    this.s.setVisibility(0);
                }
            }
            if (!Intrinsics.areEqual(data.getHideTitle(), Boolean.TRUE)) {
                DmtTextView dmtTextView3 = this.f2527t;
                Aweme aweme6 = data.getAweme();
                if (aweme6 != null) {
                    desc = aweme6.getDesc();
                } else {
                    desc = null;
                }
                dmtTextView3.setText(desc);
            }
            this.n.LIZ("displayCellWithIndex", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(getPosition())), TuplesKt.to("type", UGCMonitor.TYPE_VIDEO)));
        }
    }
}
