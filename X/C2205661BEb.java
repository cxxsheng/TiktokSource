package X;

import android.view.SurfaceView;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailAnimConfig4ScaleCover;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DPPDetailAnimReplaceExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.DPPC2FeedDetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.DPPC2FeedDetailFeedUIExtension;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.DPPC2FeedDetailMobExtension;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPInnerReplace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedChunkExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS28S0600000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205661BEb {
    public static final C2205661BEb LIZ = new C2205661BEb();
    public static boolean LIZIZ;

    public static void LIZ(View view, View view2, DetailPagePanelParams params, Aweme data, FragmentActivity context, Map map) {
        Aweme aweme;
        String aid;
        String str;
        String str2;
        SurfaceView surfaceView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        View view3;
        Aweme aweme2;
        FallCardStruct fallCardStruct;
        View view4 = view2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZIZ) {
            return;
        }
        Lazy lazy = DPPInnerReplace.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
            C1230970i1s.LIZIZ(DetailFeedServiceImpl.LIZ().getUltraDetailActivityClass(), params.a);
        } else {
            Class<? extends FragmentActivity> cls2 = C1230970i1s.LIZ;
            C1230970i1s.LIZIZ(DetailFeedServiceImpl.LIZ().getDetailActivityClass(), params.a);
        }
        String str3 = "";
        if (DPPC2FeedChunkExp.LIZ() && (fallCardStruct = data.fallCardStruct) != null && fallCardStruct.isTidy) {
            aweme = new Aweme();
            aweme.update(data);
            aweme.putOtherParams("aweme_set_not_update", Boolean.TRUE);
            Object otherParam = data.getOtherParam("pre_item_from");
            if (otherParam == null) {
                otherParam = "";
            }
            aweme.putOtherParams("pre_item_from", otherParam);
        } else {
            aweme = data;
        }
        if (((Boolean) lazy.getValue()).booleanValue()) {
            DetailFeedScene detailFeedScene = DetailFeedScene.RECOMMEND_PAGE;
            String eventType = params.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            C551550LdO.LIZ(detailFeedScene, eventType, new ALambdaS28S0600000_26(view4, view, (View) params, (DetailPagePanelParams) aweme, (Aweme) context, (FragmentActivity) map, (Map<String, String>) 0));
            return;
        }
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        Aweme aweme3 = params.b.getAweme();
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            str3 = aid2;
        }
        detailFeedParam.setAid(str3);
        detailFeedParam.setAwemeType(String.valueOf(aweme.getAwemeType()));
        detailFeedParam.setPreviousPage(params.getEventType());
        detailFeedParam.setEventType("recommend_page");
        detailFeedParam.setEnterFrom("recommend_page");
        detailFeedParam.enableSlidesRelated = false;
        detailFeedParam.setFromGroupId(aid);
        detailFeedParam.setReportPlayTimeInDetail(true);
        detailFeedParam.setVideoClickPrerenderParams(new C0UUW(aweme, C1690690tzM.LIZJ()));
        detailFeedParam.setProcessId(params.n);
        HashMap<String, String> extra = detailFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        extra.put("dpp_detail_title", params.s);
        HashMap<String, String> extra2 = detailFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra2, "extra");
        VideoItemParams videoItemParams = params.b;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && aweme2.isAd()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extra2.put("from_group_if_ad", str);
        HashMap<String, String> extra3 = detailFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra3, "extra");
        String aid3 = detailFeedParam.getAid();
        if (map != null) {
            str2 = (String) map.get("key_word");
        } else {
            str2 = null;
        }
        extra3.put("recommend_rank", String.valueOf(params.LLIILII(aid3, str2)));
        HashMap<String, String> extra4 = detailFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra4, "extra");
        extra4.put("enter_panel_action", params.d);
        if (map != null) {
            detailFeedParam.extra.putAll(map);
        }
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.withParam("id", aweme.getAid());
        if (!C2AnimCardReplaceCoverExp.LIZ()) {
            view4 = view;
        }
        if (view4 != null) {
            C2205691BEe c2205691BEe = (C2205691BEe) DPPDetailAnimReplaceExp.LIZIZ.getValue();
            if (c2205691BEe.LIZ()) {
                BaseFeedPlayerView feedPlayerView = params.b.getFeedPlayerAbility().getFeedPlayerView();
                if (feedPlayerView != null && (videoSurfaceHolderLJ = feedPlayerView.LJ()) != null && (view3 = videoSurfaceHolderLJ.getView()) != null && (view3 instanceof SurfaceView)) {
                    surfaceView = (SurfaceView) view3;
                } else {
                    surfaceView = null;
                }
                detailFeedRouterBuildRoute.animConfig(new C1BGD(aweme, view4, c2205691BEe.LIZLLL(), c2205691BEe.LIZJ(), c2205691BEe.LIZIZ(), true, surfaceView, false, 128));
            } else {
                detailFeedRouterBuildRoute.animConfig(new DetailAnimConfig4ScaleCover(view4, aweme));
            }
        }
        detailFeedRouterBuildRoute.uiExtension(DPPC2FeedDetailFeedUIExtension.class);
        String eventType2 = params.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        detailFeedRouterBuildRoute.dataExtension(DPPC2FeedDetailFeedDataExtension.class, C1229970i0G.LIZ(aweme, eventType2, true, params.getAweme().getAid(), null, null, 48));
        detailFeedRouterBuildRoute.mobExtension(DPPC2FeedDetailMobExtension.class);
        detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.1BEc
            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void onExit() {
                C2205661BEb.LIZ.getClass();
                C2205661BEb.LIZIZ = false;
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void O1(DetailDataEvent detailDataEvent) {
                IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJIIJ(Aweme aweme4) {
                Intrinsics.checkNotNullParameter(aweme4, "aweme");
                C2205661BEb.LIZ.getClass();
                C2205661BEb.LIZIZ = false;
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJLIIL(Aweme aweme4) {
                Intrinsics.checkNotNullParameter(aweme4, "aweme");
                IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme4);
                String aid4 = aweme4.getAid();
                if (aid4 != null) {
                    SearchEntranceService searchEntranceService = SearchEntranceService.INSTANCE;
                    if (searchEntranceService.getSearchC2VariableCollector().isEnable()) {
                        searchEntranceService.getSearchC2VariableCollector().LJ(C2Scene.FEED_RECOMMEND_PAGE.getValue(), aid4, false);
                    }
                }
            }
        }, null);
        LIZIZ = true;
        detailFeedRouterBuildRoute.open();
    }
}
