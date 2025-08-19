package Y;

import X.C0G0D;
import X.C0IJF;
import X.C0XNL;
import X.C1298460jmj;
import X.C1306280jzL;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1323210kQe;
import X.C1EAQ;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ACListenerS16S0101000_28 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS16S0101000_28 aCListenerS16S0101000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS16S0101000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0101000_28.class.getName());
            LIZ$0(aCListenerS16S0101000_28, view);
        }
    }

    public static final void onClick$1(ACListenerS16S0101000_28 aCListenerS16S0101000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS16S0101000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0101000_28.class.getName());
            LIZ$1(aCListenerS16S0101000_28, view);
        }
    }

    public static void LIZ$0(ACListenerS16S0101000_28 aCListenerS16S0101000_28, View view) {
        String aid;
        Long lValueOf;
        String aid2;
        aCListenerS16S0101000_28.getClass();
        String strLJFF = C0IJF.LJIIL().LJFF(((C1323210kQe) aCListenerS16S0101000_28.l0).getQContext().context(), ((C1323210kQe) aCListenerS16S0101000_28.l0).q);
        String simpleName = null;
        if (!TextUtils.isEmpty(strLJFF)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Aweme awemeLJJIJLIJ = ((C1323210kQe) aCListenerS16S0101000_28.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            } else {
                aid = null;
            }
            String str = "";
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("enter_from", "click_bar");
            eventMapBuilderNewBuilder.appendParam("tag_label", AdDataUtilsServiceImpl.LJJ().LIZLLL(aCListenerS16S0101000_28.i1));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("starmap_bar_review_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomStarAtlasPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomStarAtlasPresenter$onAsyncBind$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomStarAtlasPresenter$onAsyncBind$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            Uri.Builder builderBuildUpon = Uri.parse(strLJFF).buildUpon();
            builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, "video_status");
            Aweme awemeLJJIJLIJ2 = ((C1323210kQe) aCListenerS16S0101000_28.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (aid2 = awemeLJJIJLIJ2.getAid()) != null) {
                str = aid2;
            }
            builderBuildUpon.appendQueryParameter("item_id", str);
            Aweme awemeLJJIJLIJ3 = ((C1323210kQe) aCListenerS16S0101000_28.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                lValueOf = Long.valueOf(awemeLJJIJLIJ3.getStarAtlasOrderId());
            } else {
                lValueOf = null;
            }
            builderBuildUpon.appendQueryParameter("order_id", String.valueOf(C0G0D.LJII(lValueOf)));
            CommerceService.LJIILLIIL().LIZIZ(((C1323210kQe) aCListenerS16S0101000_28.l0).getQContext().context(), builderBuildUpon.toString());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0101000_28.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomStarAtlasPresenter$onAsyncBind$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomStarAtlasPresenter$onAsyncBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS16S0101000_28 aCListenerS16S0101000_28, View view) {
        String simpleName;
        aCListenerS16S0101000_28.getClass();
        Boolean boolLIZIZ = UiExtKt.LIZIZ(view);
        if (boolLIZIZ != null) {
            boolLIZIZ.booleanValue();
            C1306280jzL c1306280jzL = (C1306280jzL) aCListenerS16S0101000_28.l0;
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(c1306280jzL.d, c1306280jzL.a.getWidth(), ((C1306280jzL) aCListenerS16S0101000_28.l0).a.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
            c1311270k7OLJFF.LIZIZ = "Feed";
            c1311270k7OLJFF.LIZJ = "Album";
            c1311270k7OLJFF.LJIIJJI = 0;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C1306280jzL) aCListenerS16S0101000_28.l0).itemView.getContext(), "//teen_mode_only/album_detail");
            smartRouteBuildRoute.withParam("album_info", (Serializable) ((C1306280jzL) aCListenerS16S0101000_28.l0).e);
            smartRouteBuildRoute.withParam("enter_from", "personal_homepage_favourite");
            smartRouteBuildRoute.withParam("rank", aCListenerS16S0101000_28.i1);
            smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
            smartRouteBuildRoute.withParam("mob_map", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "personal_homepage_favourite"), TuplesKt.to("enter_position", "favourite_album"), TuplesKt.to("personal_homepage_tab", "collect")));
            smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
            HashMap map = new HashMap();
            map.put("previous_page", "personal_homepage_favourite");
            smartRouteBuildRoute.withParam("pass_through_mob_map", map);
            smartRouteBuildRoute.open();
            Map<String, String> mapH2 = ((C1306280jzL) aCListenerS16S0101000_28.l0).h2();
            mapH2.put("is_album_cover_played", "0");
            C1298460jmj.LIZ.onEvent("teen_album_click", mapH2);
            EventBusWrapper.post(new Object() { // from class: X.0jw4
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0101000_28.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.awe113.col1.vie.TeenCollectItemAlbumViewHolder$bind$1", "com_ss_android_ugc_aweme_teen_profile_awemelist_collection_viewholder_TeenCollectItemAlbumViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS16S0101000_28(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
