package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.TagRateAggInfo;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20778916Cq extends LifeServiceRateListLynxFragment implements InterfaceC1057810dWa {
    public static final /* synthetic */ int s = 0;
    public ICommentListPageContainer c;
    public boolean d;
    public Aweme e;
    public PoiStruct f;
    public PoiTradeGoodsLifeComment g;
    public TagRateAggInfo j;
    public UgcSceneType k;
    public boolean o;
    public boolean p;
    public boolean q;
    public long r;
    public String h = "";
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f4257m = "";
    public String n = "";

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment
    public final Uri adapterPad(Uri result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment
    public final void clientResponseLoaded() {
        this.d = true;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment
    public final String getDefaultLynxUrl() {
        return "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Flife%2Fmc%2Flynx%2Flife_mc_lynx_rate_list_page%2Fsimple_rate_list_page%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff&status_font_dark=1&status_font_mode=3&status_bar_bg_color=FFFFFFFF&container_bg_color=FFFFFF&use_bdx=1&enable_code_cache=1&dynamic=3";
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment
    public final String getPageName() {
        return "video_ugc_rate_list";
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/ugc/LifeServiceRateListTabLynxFragment";
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LifeServiceRateListTabLynxFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment
    public final boolean isDarkMode() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            return CommentServiceImpl.LLLL().LJJIJIL(activity);
        }
        return false;
    }

    public final EventMapBuilder uV() {
        Map mapEmptyMap;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle == null || (mapEmptyMap = poiBundle.ugcMobParams) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C0BEH.LIZIZ(mapEmptyMap, eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        String tagRateTypeText;
        long jLongValue;
        Long totalCount;
        StringBuilder sb = StringBuilderCache.get();
        TagRateAggInfo tagRateAggInfo = this.j;
        if (tagRateAggInfo != null) {
            tagRateTypeText = tagRateAggInfo.getTagRateTypeText();
        } else {
            tagRateTypeText = null;
        }
        sb.append(tagRateTypeText);
        sb.append(' ');
        TagRateAggInfo tagRateAggInfo2 = this.j;
        if (tagRateAggInfo2 != null && (totalCount = tagRateAggInfo2.getTotalCount()) != null) {
            jLongValue = totalCount.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append((Object) C1042430d7m.LIZ(jLongValue));
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        View viewRealView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        UIList uIList;
        LynxView lynxView;
        IKitViewService kitView;
        BulletContainerView bulletContainer = getBulletContainer();
        if (bulletContainer != null && (kitView = bulletContainer.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector("rate-card-list-list");
        } else {
            lynxBaseUIFindUIByIdSelector = null;
        }
        if (!(lynxBaseUIFindUIByIdSelector instanceof UIList) || (uIList = (UIList) lynxBaseUIFindUIByIdSelector) == null) {
            return null;
        }
        return uIList.getRecyclerView();
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment
    public final void parseData() {
        String rateRouterUrl;
        Integer numValueOf;
        String str;
        String str2;
        String str3;
        String rateRouterUrl2;
        TagRateAggInfo tagRateAggInfo = this.j;
        boolean z = false;
        if (tagRateAggInfo != null && (rateRouterUrl2 = tagRateAggInfo.getRateRouterUrl()) != null && rateRouterUrl2.length() > 0) {
            z = true;
        }
        HashMap<String, String> map = null;
        if (z) {
            TagRateAggInfo tagRateAggInfo2 = this.j;
            if (tagRateAggInfo2 != null) {
                rateRouterUrl = tagRateAggInfo2.getRateRouterUrl();
            } else {
                rateRouterUrl = null;
            }
        } else {
            rateRouterUrl = "aweme://poi/ugc/rate/list";
        }
        Uri uri = Uri.parse(rateRouterUrl);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(uri);
        Intrinsics.checkNotNull(builderBuildUpon);
        UgcSceneType ugcSceneType = this.k;
        if (ugcSceneType != null) {
            numValueOf = Integer.valueOf(ugcSceneType.getValue());
        } else {
            numValueOf = null;
        }
        vV(builderBuildUpon, uri, "scene_type", String.valueOf(numValueOf));
        String str4 = this.l;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        vV(builderBuildUpon, uri, "poi_id", str4);
        String str6 = this.f4257m;
        if (str6 == null) {
            str6 = "";
        }
        vV(builderBuildUpon, uri, "spu_id", str6);
        String str7 = this.n;
        if (str7 == null) {
            str7 = "";
        }
        vV(builderBuildUpon, uri, "module_type", str7);
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        String str8 = ProfileManager.VERSION;
        if (!zIsLocationEnabled) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        vV(builderBuildUpon, uri, "location_permission", str);
        if (C1488660ojV.LIZIZ()) {
            str8 = "0";
        }
        vV(builderBuildUpon, uri, "show_rate_digg_hint", str8);
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle != null) {
            map = poiBundle.ugcMobParams;
        }
        vV(builderBuildUpon, uri, "ugc_mob_params", FormatExtensionKtKt.toJSONString(map));
        PoiBundle poiBundle2 = getPoiBundle();
        if (poiBundle2 == null || (str2 = poiBundle2.from) == null) {
            str2 = "";
        }
        vV(builderBuildUpon, uri, "enter_from", str2);
        PoiBundle poiBundle3 = getPoiBundle();
        if (poiBundle3 != null && (str3 = poiBundle3.enterMethod) != null) {
            str5 = str3;
        }
        vV(builderBuildUpon, uri, "enter_method", str5);
        setRouterUrl(builderBuildUpon.build().toString());
    }

    @Override // X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.c = commentListPageContainer;
    }

    @Override // X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        long commentCount;
        String str2;
        TagRateAggInfo tagRateAggInfo;
        Integer showTagRateTab;
        AwemeStatistics statistics;
        if (!this.p) {
            Aweme aweme = this.e;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                commentCount = statistics.getCommentCount();
            } else {
                commentCount = 0;
            }
            if (commentCount <= 0 && (tagRateAggInfo = this.j) != null && (showTagRateTab = tagRateAggInfo.getShowTagRateTab()) != null && showTagRateTab.intValue() == 1) {
                str2 = "landing";
            } else {
                str2 = str;
            }
            C1001060c33 c1001060c33LIZIZ = new C1001050c32(null).LIZIZ();
            EventMapBuilder eventMapBuilderUV = uV();
            eventMapBuilderUV.appendParam("enter_method", str2);
            Map<String, String> mapBuilder = eventMapBuilderUV.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1001060c33LIZIZ.LIZ("show_poi_video_comment_tab", mapBuilder);
            this.p = true;
        }
        if (Intrinsics.areEqual(str, "click_tab")) {
            C1001060c33 c1001060c33LIZIZ2 = new C1001050c32(null).LIZIZ();
            Map<String, String> mapBuilder2 = uV().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1001060c33LIZIZ2.LIZ("click_poi_video_comment_tab_entrance", mapBuilder2);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && !this.d) {
            if (this.o) {
                setActivityCreateTime(Long.valueOf(SystemClock.elapsedRealtime()));
                View view = getView();
                if (view != null) {
                    initFmp(view);
                }
                getLoadRequestResult().set(0);
                BulletContainerView bulletContainer = getBulletContainer();
                if (bulletContainer != null) {
                    bulletContainer.reLoadUri();
                }
                this.o = false;
            }
            String routerUrl = getRouterUrl();
            if (routerUrl == null) {
                routerUrl = "";
            }
            fetchData(routerUrl);
            this.r = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    @Override // X.InterfaceC1057810dWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentRootChange(com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r8) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20778916Cq.onCommentRootChange(com.ss.android.ugc.aweme.comment.root.CommentRoot):void");
    }

    @Override // X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        if (z && videoCommentPageParam != null) {
            videoCommentPageParam.getLocatePageType();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment
    public final Map<String, Object> getLynxParams(boolean z, String str) {
        Map<String, Object> lynxParams = super.getLynxParams(z, str);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            lynxParams.put("is_open_dark", Integer.valueOf(ObjectExtKt.toInt(CommentServiceImpl.LLLL().LJJIJIL(activity))));
            lynxParams.put("start_time", Long.valueOf(this.r));
        }
        return lynxParams;
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        if (!this.q) {
            C1001060c33 c1001060c33LIZIZ = new C1001050c32(null).LIZIZ();
            Map<String, String> mapBuilder = uV().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1001060c33LIZIZ.LIZ("show_poi_video_comment_tab_entrance", mapBuilder);
            this.q = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String strLJIILIIL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2971, viewGroup, false);
        parseData();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initStatusView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ == null || (strLJIILIIL = poiSettingLIZ.LJIILIIL()) == null) {
            strLJIILIIL = "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Flife%2Fmc%2Flynx%2Flife_mc_lynx_rate_list_page%2Fsimple_rate_list_page%2Ftemplate.js&hide_nav_bar=1&trans_status_bar=1&loading_bgcolor=ffffff&status_bar_color=ffffff&status_font_dark=1&status_font_mode=3&status_bar_bg_color=FFFFFFFF&container_bg_color=FFFFFF&use_bdx=1&enable_code_cache=1&dynamic=3";
        }
        loadUrl(strLJIILIIL, getLynxParams(true, ""));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void vV(Uri.Builder builder, Uri uri, String str, String str2) {
        if (uri.getQueryParameter(str) == null) {
            builder.appendQueryParameter(str, str2);
        }
    }
}
