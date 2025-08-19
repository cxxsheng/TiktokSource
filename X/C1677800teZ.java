package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedChunkExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677800teZ {
    public static final void LIZIZ(DetailPagePanelParams params, C2CardContext cardContext, Map<String, String> map) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Context context = cardContext.c.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            if (!NetworkUtils.isNetworkAvailable(fragmentActivity)) {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
                return;
            }
            Aweme aweme = cardContext.l;
            if (aweme == null) {
                return;
            }
            View view = cardContext.k;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cw__res_0x7f0a1738);
            }
            View view2 = cardContext.k;
            C2205661BEb.LIZ.getClass();
            C2205661BEb.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, view2, params, aweme, fragmentActivity, map);
        }
    }

    public static final void LIZ(final DetailPagePanelParams params, C2CardContext cardContext, final Map<String, String> map) {
        final FragmentActivity fragmentActivity;
        final Aweme aweme;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final String aid;
        View view;
        DraweeView draweeView;
        Drawable drawable;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        Bitmap bitmap;
        AbstractDraweeController abstractDraweeController;
        FallCardStruct fallCardStruct;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Context context = cardContext.c.getContext();
        Bitmap bitmap2 = null;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (aweme = cardContext.l) == null) {
            return;
        }
        View view2 = cardContext.k;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cw__res_0x7f0a1738);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        final View view3 = cardContext.k;
        if (C1BJZ.LIZ()) {
            C1BJX.LIZ(fragmentActivity, aweme);
        }
        C2205661BEb.LIZ.getClass();
        String str = "";
        if (DPPC2FeedChunkExp.LIZ() && (fallCardStruct = aweme.fallCardStruct) != null && fallCardStruct.isTidy) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//slides/detail");
            smartRouteBuildRoute.withParam("enter_from", "recommend_page");
            smartRouteBuildRoute.withParam("enter_method", "click");
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            smartRouteBuildRoute.withParam("id", str);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    smartRouteBuildRoute.withParam(entry.getKey(), entry.getValue());
                }
            }
            smartRouteBuildRoute.open();
            return;
        }
        Aweme aweme2 = params.b.getAweme();
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        InterfaceC1067450dm8 interfaceC1067450dm8 = new InterfaceC1067450dm8() { // from class: X.0hzI
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params2) {
                String str2;
                Intrinsics.checkNotNullParameter(params2, "params");
                params2.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
                params2.LIZJ(params.n, "process_id", false, "default");
                params2.LIZJ(aid, "from_group_id", false, "default");
                params2.LIZJ(aid, "rec_from_group_id", false, "default");
                params2.LIZJ(2, "flow_type", false, "default");
                DetailPagePanelParams detailPagePanelParams = params;
                String aid3 = aweme.getAid();
                Map<String, String> map2 = map;
                if (map2 != null) {
                    str2 = map2.get("key_word");
                } else {
                    str2 = null;
                }
                params2.LIZJ(String.valueOf(detailPagePanelParams.LLIILII(aid3, str2)), "recommend_rank", false, "default");
                params2.LIZJ(params.d, "dual_scene_enter_method", false, "default");
                Map<String, String> map3 = map;
                if (map3 != null) {
                    for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                        params2.LIZJ(entry2.getValue(), entry2.getKey(), false, "default");
                    }
                }
            }
        };
        C826420WNh c826420WNh = new C826420WNh();
        c826420WNh.LIZJ.put("index", 0);
        c826420WNh.LIZIZ = "feed";
        c826420WNh.LIZ = "recommend_page";
        c826420WNh.LIZJ.put("enableAutoPlay", Boolean.FALSE);
        C826410WNg c826410WNgLIZ = c826420WNh.LIZ();
        SlidesDetailParamsProxy.Companion.getClass();
        SlidesDetailParamsProxy.Builder builderLIZIZ = C1678930tgO.LIZIZ();
        builderLIZIZ.LJIILJJIL(2);
        builderLIZIZ.LJI("click");
        String aid3 = aweme.getAid();
        if (aid3 != null) {
            str = aid3;
        }
        builderLIZIZ.LIZLLL(str);
        builderLIZIZ.LJIIL(params.getEventType());
        builderLIZIZ.LJIILIIL(interfaceC1067450dm8);
        builderLIZIZ.LJFF(false);
        builderLIZIZ.LJIIJJI(0);
        Bundle bundle = new Bundle();
        bundle.putString("from_gid", aweme.getAid());
        builderLIZIZ.setOptExtraBundle(bundle);
        C1673290tXI.LIZIZ(c826410WNgLIZ, builderLIZIZ);
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        bundle3.putString("stay_from", "feed");
        bundle2.putBundle("stay_time", bundle3);
        builderLIZIZ.LIZJ(bundle2);
        if (PhotosFlowPageOpenOpt3AB.LIZ("recommend_page") && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof SmartImageView) && (draweeView = (DraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            DraweeController controller = draweeView.getController();
            if ((controller instanceof PipelineDraweeController) && (abstractDraweeController = (AbstractDraweeController) controller) != null) {
                drawable = abstractDraweeController.getDrawable();
            } else {
                drawable = null;
            }
            if ((drawable instanceof BitmapDrawable) && (bitmapDrawable2 = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable2.getBitmap()) != null) {
                bitmap2 = bitmap;
            } else {
                Drawable drawable2 = draweeView.getDrawable();
                if ((drawable2 instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable2) != null) {
                    bitmap2 = bitmapDrawable.getBitmap();
                }
            }
            builderLIZIZ.LJ(bitmap2);
        }
        SlidesStartContext slidesStartContext = new SlidesStartContext(fragmentActivity, aweme, "recommend_page", builderLIZIZ);
        if (C2AnimCardReplaceCoverExp.LIZ()) {
            view = view3;
        } else {
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        slidesStartContext.LJIIIZ = view;
        C1079290e5E.LIZIZ.LIZ(slidesStartContext, new IEnterResultHandler() { // from class: X.0tea
            @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
            public final void onEnterFail() {
                C2205661BEb c2205661BEb = C2205661BEb.LIZ;
                DetailPagePanelParams detailPagePanelParams = params;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                Aweme aweme3 = aweme;
                View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view5 = view3;
                c2205661BEb.getClass();
                C2205661BEb.LIZ(view4, view5, detailPagePanelParams, aweme3, fragmentActivity2, null);
            }
        });
    }
}
