package X;

import Y.ACListenerS56S0100000_19;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.PoiInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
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
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y7D, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7D extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int y = 0;
    public final SearchVideoView k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f2524m;
    public final AppCompatImageView n;
    public final RemoteImageView o;
    public final RemoteImageView p;
    public final AppCompatTextView q;
    public final AppCompatTextView r;
    public final Integer[] s;

    /* renamed from: t, reason: collision with root package name */
    public SearchHorizontalData f2525t;
    public ItemMobParam u;
    public C0Y7E v;
    public final C0Y7F w;
    public String x;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final ImageView j2() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final SearchVideoView l2() {
        return this.k;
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
            SearchHorizontalData searchHorizontalData = this.f2525t;
            String aid = null;
            if (searchHorizontalData != null && searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.f2525t;
                if (searchHorizontalData2 != null && (aweme = searchHorizontalData2.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (TextUtils.equals(aid, c871930Y2i.LJFF) && (searchVideoDataProviderT0 = T0()) != null && (pVarLIZJ = searchVideoDataProviderT0.LIZJ()) != null) {
                    pVarLIZJ.LIZLLL = -1L;
                }
            }
        }
    }

    public final void q2(String str) throws JSONException {
        String str2;
        String aid;
        String authorUid;
        Aweme aweme;
        String aid2;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        PoiStruct poiStruct;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_type", "poi");
        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
        SearchHorizontalData searchHorizontalData = this.f2525t;
        String str3 = "";
        if (searchHorizontalData == null || (aweme4 = searchHorizontalData.getAweme()) == null || (poiStruct = aweme4.getPoiStruct()) == null || (str2 = poiStruct.poiId) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        SearchHorizontalData searchHorizontalData2 = this.f2525t;
        if (searchHorizontalData2 == null || (aweme3 = searchHorizontalData2.getAweme()) == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        SearchHorizontalData searchHorizontalData3 = this.f2525t;
        if (searchHorizontalData3 == null || (aweme2 = searchHorizontalData3.getAweme()) == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C0Y7E c0y7e = this.v;
        C0Y7E c0y7e2 = null;
        if (c0y7e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", c0y7e.LIZIZ());
        JSONObject jSONObject = new JSONObject();
        ItemMobParam itemMobParam = this.u;
        if (itemMobParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam = null;
        }
        jSONObject.put("search_id", itemMobParam.LJIIL);
        C0Y7E c0y7e3 = this.v;
        if (c0y7e3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e3 = null;
        }
        jSONObject.put("search_result_id", c0y7e3.LIZLLL());
        SearchHorizontalData searchHorizontalData4 = this.f2525t;
        if (searchHorizontalData4 != null && (aweme = searchHorizontalData4.getAweme()) != null && (aid2 = aweme.getAid()) != null) {
            str3 = aid2;
        }
        jSONObject.put("list_item_id", str3);
        eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C0Y7E c0y7e4 = this.v;
        if (c0y7e4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
        } else {
            c0y7e2 = c0y7e4;
        }
        eventMapBuilderNewBuilder.appendParam("token_type", c0y7e2.LIZ());
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_search_anchor");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.xsearch.foodhorizontal.SearchFoodHorizontalVideoViewHolder", "com.ss.android.ugc.aweme.xsearch.foodhorizontal.SearchFoodHorizontalVideoViewHolder", "mobPoiAnchor", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y7D(View itemView, InterfaceC872300Y3t mContainerStatusProvider, a0 scrollManager, C0Y11 mPlayVideoObserver, C0Y8U c0y8u) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        this.k = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_);
        this.f2524m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        this.n = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vef);
        this.o = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.p = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uw);
        this.q = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.r = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ehv);
        Integer[] numArr = new Integer[10];
        int i = 0;
        do {
            numArr[i] = 0;
            i++;
        } while (i < 10);
        this.s = numArr;
        this.x = "";
        EventBusWrapper.register(this);
        LJJLL(new C872590Y4w(T0(), this.k));
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        T0();
        this.w = new C0Y7F(context, c0y8u, mContainerStatusProvider);
        this.k.setTapContainer((LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lvl), new ACListenerS56S0100000_19(this, 81));
        numArr[0] = Integer.valueOf(R.drawable.__res_0x7f085523);
        numArr[1] = Integer.valueOf(R.drawable.__res_0x7f085525);
        numArr[2] = Integer.valueOf(R.drawable.__res_0x7f085526);
        numArr[3] = Integer.valueOf(R.drawable.__res_0x7f085527);
        numArr[4] = Integer.valueOf(R.drawable.__res_0x7f085528);
        numArr[5] = Integer.valueOf(R.drawable.__res_0x7f085529);
        numArr[6] = Integer.valueOf(R.drawable.__res_0x7f08552a);
        numArr[7] = Integer.valueOf(R.drawable.__res_0x7f08552b);
        numArr[8] = Integer.valueOf(R.drawable.__res_0x7f08552c);
        numArr[9] = Integer.valueOf(R.drawable.__res_0x7f085524);
    }

    public final void p2(String docId, SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2, List<? extends Aweme> awemeList) throws JSONException {
        float f;
        float fDip2Px;
        int iFloatValue;
        String aid;
        Aweme aweme;
        Float floatOrNull;
        C872590Y4w c872590Y4w;
        SearchExtraStruct searchExtraStruct;
        PoiInfo poiInfo;
        List<UrlModel> imagesLight;
        List<UrlModel> images;
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.f2525t = data;
        this.x = docId;
        this.u = itemMobParam;
        this.v = new C0Y7E(itemMobParam, map, i, data.getAweme());
        ItemMobParam itemMobParam2 = this.u;
        if (itemMobParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam2 = null;
        }
        C0Y7E c0y7e = this.v;
        if (c0y7e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e = null;
        }
        String strLIZ = c0y7e.LIZ();
        itemMobParam2.getClass();
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        itemMobParam2.LJJIIZI = strLIZ;
        C878160YQh c878160YQh = C878160YQh.LIZ;
        ItemMobParam itemMobParam3 = this.u;
        if (itemMobParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam3 = null;
        }
        C0Y7E c0y7e2 = this.v;
        if (c0y7e2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e2 = null;
        }
        itemMobParam3.LJIIZILJ(c0y7e2.LIZIZ());
        itemMobParam3.LJIL = new ALambdaS905S0100000_21(this, 231);
        itemMobParam3.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(445));
        c878160YQh.LIZ(itemMobParam3);
        C0Y7F c0y7f = this.w;
        c0y7f.getClass();
        c0y7f.h = docId;
        c0y7f.d = map;
        c0y7f.e = itemMobParam;
        c0y7f.f = data;
        c0y7f.g = i2;
        c0y7f.j = new C0Y7E(itemMobParam, map, i, data.getAweme());
        c0y7f.k = awemeList;
        SearchVideoDataProvider searchVideoDataProviderT0 = T0();
        if (searchVideoDataProviderT0 != null) {
            searchVideoDataProviderT0.A = i;
            searchVideoDataProviderT0.x = itemMobParam;
            searchVideoDataProviderT0.LJIIIZ(docId);
        }
        C0Y82 c0y82LLJL = LLJL();
        if (c0y82LLJL != null) {
            c0y82LLJL.l = getAdapterPosition();
        }
        Integer numValueOf = Integer.valueOf(i);
        int iIntValue = numValueOf.intValue();
        if (iIntValue >= 0 && iIntValue < 10) {
            int iIntValue2 = numValueOf.intValue();
            AppCompatImageView appCompatImageView = this.n;
            appCompatImageView.setImageDrawable(ContextCompat.getDrawable(appCompatImageView.getContext(), this.s[iIntValue2].intValue()));
        }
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
        ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = i3;
        marginLayoutParams.height = iDip2Px2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, marginLayoutParams);
        this.f2524m.getLayoutParams().width = i3;
        this.f2524m.getLayoutParams().height = iDip2Px2;
        this.l.getLayoutParams().width = i3;
        this.l.getLayoutParams().height = iDip2Px2;
        ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.rightMargin = iDip2Px;
        marginLayoutParams2.width = i3;
        Aweme aweme2 = data.getAweme();
        if (aweme2 != null) {
            this.k.bind(aweme2);
            h2(aweme2, this.l, aweme2.getVideo(), "SearchFoodHorizontalVideoViewHolder");
        }
        Aweme aweme3 = data.getAweme();
        if (aweme3 != null && (searchExtraStruct = aweme3.getSearchExtraStruct()) != null && (poiInfo = searchExtraStruct.getPoiInfo()) != null) {
            FrescoHelper.LJIIJJI(poiInfo.getCover(), this.o);
            this.q.setText(poiInfo.getPoiName());
            this.r.setText(poiInfo.getPoiDesc());
            if (C0Z8X.LIZ(this.itemView.getContext())) {
                List<UrlModel> images2 = poiInfo.getImages();
                if (images2 != null && images2.size() > 0) {
                    this.p.setVisibility(0);
                    FrescoHelper.LJIIJJI(images2.get(0), this.p);
                }
                if (poiInfo.getImages() == null || ((images = poiInfo.getImages()) != null && images.size() == 0)) {
                    this.p.setVisibility(8);
                }
            } else {
                List<UrlModel> imagesLight2 = poiInfo.getImagesLight();
                if (imagesLight2 != null && imagesLight2.size() > 0) {
                    this.p.setVisibility(0);
                    FrescoHelper.LJIIJJI(imagesLight2.get(0), this.p);
                }
                if (poiInfo.getImagesLight() == null || ((imagesLight = poiInfo.getImagesLight()) != null && imagesLight.size() == 0)) {
                    this.p.setVisibility(8);
                }
            }
        }
        C0Y82 c0y82LLJL2 = LLJL();
        if (c0y82LLJL2 != null) {
            c0y82LLJL2.l = getAdapterPosition();
        }
        InterfaceC871950Y2k interfaceC871950Y2kLJJJJL = LJJJJL();
        if ((interfaceC871950Y2kLJJJJL instanceof C872590Y4w) && (c872590Y4w = (C872590Y4w) interfaceC871950Y2kLJJJJL) != null) {
            c872590Y4w.c = this.w;
        }
        ItemMobParam itemMobParam4 = this.u;
        if (itemMobParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
            itemMobParam4 = null;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam4);
        C0Y7E c0y7e3 = this.v;
        if (c0y7e3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e3 = null;
        }
        searchResultShowMobEventLIZJ.LJZ(c0y7e3.LIZ());
        C0Y7E c0y7e4 = this.v;
        if (c0y7e4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e4 = null;
        }
        c0y7e4.getClass();
        searchResultShowMobEventLIZJ.LJLLJ(UGCMonitor.TYPE_VIDEO);
        C0Y7E c0y7e5 = this.v;
        if (c0y7e5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e5 = null;
        }
        String str = c0y7e5.LIZ.LJJIIJZLJL.get("rank");
        if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
            iFloatValue = (int) floatOrNull.floatValue();
        } else {
            iFloatValue = -1;
        }
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(iFloatValue));
        C0Y7E c0y7e6 = this.v;
        if (c0y7e6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e6 = null;
        }
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(c0y7e6.LIZJ));
        SearchHorizontalData searchHorizontalData = this.f2525t;
        if (searchHorizontalData == null || (aweme = searchHorizontalData.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        searchResultShowMobEventLIZJ.LJLLILLLL(aid);
        C0Y7E c0y7e7 = this.v;
        if (c0y7e7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e7 = null;
        }
        searchResultShowMobEventLIZJ.LJLI(c0y7e7.LIZLLL());
        C0Y7E c0y7e8 = this.v;
        if (c0y7e8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e8 = null;
        }
        searchResultShowMobEventLIZJ.LJJLIIIJ(c0y7e8.LIZIZ());
        C0Y7E c0y7e9 = this.v;
        if (c0y7e9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
            c0y7e9 = null;
        }
        searchResultShowMobEventLIZJ.LJJLIIIJL(c0y7e9.LIZJ());
        searchResultShowMobEventLIZJ.post();
        q2("anchor_entrance_show");
    }
}
