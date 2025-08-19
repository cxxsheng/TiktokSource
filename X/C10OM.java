package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10OM, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10OM {
    public static void LIZ(Context context, C0G0A collectData, String enterFrom) {
        boolean z;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        User curUser = AccountProxyService.userService().getCurUser();
        if (!ProfileServiceImpl.LIZ().willShowTab(curUser, 16) && !C19512111Fk.LIZIZ.getProfileExperiment().LIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/my_collection_activity");
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("enter_from", enterFrom);
            c0vss.LIZ.putString("enter_method", "click_toast");
            c0vss.LIZ.putInt("user_favorites_type_key", 0);
            c0vss.LIZ.putString("tab_name", UGCMonitor.TYPE_VIDEO);
            smartRouteBuildRoute.withParam(c0vss.LIZ);
            smartRouteBuildRoute.open();
            return;
        }
        if ((Intrinsics.areEqual(enterFrom, "personal_homepage") || Intrinsics.areEqual(enterFrom, "collection_video") || Intrinsics.areEqual(enterFrom, "collection_music") || Intrinsics.areEqual(enterFrom, "collection_goods") || Intrinsics.areEqual(enterFrom, "collection_entertainment") || Intrinsics.areEqual(enterFrom, "collection_poi") || Intrinsics.areEqual(enterFrom, "collection_prop") || Intrinsics.areEqual(enterFrom, "collection_tag")) && (ActivityStack.getPreviousActivity() instanceof IMainActivity) && !C19512111Fk.LIZIZ.getProfileExperiment().LIZ()) {
            EventBusWrapper.post(new C2082307z0(enterFrom));
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                if (!(context instanceof ContextThemeWrapper)) {
                    return;
                }
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (!(contextWrapper.getBaseContext() instanceof Activity)) {
                    return;
                }
                Context baseContext = contextWrapper.getBaseContext();
                if (!(baseContext instanceof Activity)) {
                    return;
                } else {
                    activity = (Activity) baseContext;
                }
            }
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        boolean zIsPinchStableView = FeedPinchService.INSTANCE.isPinchStableView(context, enterFrom);
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "aweme://user/profile/");
        String uid = curUser.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        smartRouteBuildRoute2.withParam("uid", uid);
        String secUid = curUser.getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        smartRouteBuildRoute2.withParam("sec_user_id", str);
        smartRouteBuildRoute2.withParam("enter_from", enterFrom);
        smartRouteBuildRoute2.withParam("enter_method", "click_toast");
        smartRouteBuildRoute2.withParam("tab_type", 16);
        smartRouteBuildRoute2.withParam("collection_to_sub_tab", true);
        smartRouteBuildRoute2.withParam("collection_sub_tab_id", 5);
        smartRouteBuildRoute2.withParam("pinch_zoom", zIsPinchStableView ? 1 : 0);
        smartRouteBuildRoute2.open();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_homepage", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("enter_method", "favourite_landing")), "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectLanding", "com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectLanding", "jump", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/platform/collect/imp/music/CollectDataMusicCard;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
