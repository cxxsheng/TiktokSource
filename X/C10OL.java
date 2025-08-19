package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10OL, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10OL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Context context, String str) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/my_collection_activity");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("enter_from", str);
        c0vss.LIZ.putString("enter_method", "click_toast");
        c0vss.LIZ.putInt("user_favorites_type_key", 0);
        c0vss.LIZ.putString("tab_name", UGCMonitor.TYPE_VIDEO);
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
    }

    public static void LIZ(Context context, int i, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LIZLLL(context, enterFrom, Boolean.FALSE, false, i, enterMethod);
    }

    public static void LIZIZ(Context context, String enterFrom, Boolean bool, boolean z, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String stringValue = ABManager.getInstance().getStringValue(true, "favorite_tips_landing_schema", 31744, "");
        if (stringValue != null && !StringsKt__StringsKt.isBlank(stringValue)) {
            if (Intrinsics.areEqual(stringValue, "aweme://user/profile/")) {
                LIZLLL(context, enterFrom, bool, z, i, "favourite_folder_toast_landing");
                return;
            } else {
                LIZJ(context, enterFrom);
                return;
            }
        }
        LIZJ(context, enterFrom);
    }

    public static void LIZLLL(Context context, String str, Boolean bool, boolean z, int i, String str2) {
        Activity activity;
        String stringExtra;
        boolean z2;
        Activity activity2;
        Intent intent;
        User curUser = AccountProxyService.userService().getCurUser();
        if (!ProfileServiceImpl.LIZ().willShowTab(curUser, 16) && !C19512111Fk.LIZIZ.getProfileExperiment().LIZ()) {
            LIZJ(context, str);
            return;
        }
        if ((Intrinsics.areEqual(str, "personal_homepage") || Intrinsics.areEqual(str, "collection_video") || Intrinsics.areEqual(str, "collection_music") || Intrinsics.areEqual(str, "collection_goods") || Intrinsics.areEqual(str, "collection_entertainment") || Intrinsics.areEqual(str, "collection_poi") || Intrinsics.areEqual(str, "collection_prop") || Intrinsics.areEqual(str, "collection_tag")) && (ActivityStack.getPreviousActivity() instanceof IMainActivity) && !C19512111Fk.LIZIZ.getProfileExperiment().LIZ()) {
            EventBusWrapper.post(new C2082307z0(str));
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
        if (!(context instanceof Activity) || (activity2 = (Activity) context) == null || (intent = activity2.getIntent()) == null || (stringExtra = intent.getStringExtra("tab_enter_method")) == null) {
            stringExtra = "click_toast";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
        smartRouteBuildRoute.withParam("uid", curUser.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", curUser.getSecUid());
        smartRouteBuildRoute.withParam("enter_from", str);
        if (i >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        smartRouteBuildRoute.withParam("collection_to_sub_tab", z2);
        smartRouteBuildRoute.withParam("collection_sub_tab_id", i);
        smartRouteBuildRoute.withParam("enter_method", stringExtra);
        smartRouteBuildRoute.withParam("tab_type", 16);
        smartRouteBuildRoute.withParam("collection_to_folder_sub_tab", z);
        smartRouteBuildRoute.withParam("pinch_zoom", 0);
        smartRouteBuildRoute.withParam("is_from_toast", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        smartRouteBuildRoute.open();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_homepage", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", str), TuplesKt.to("enter_method", str2), TuplesKt.to("tab_name", "collection")), "com.ss.android.ugc.aweme.feed.widget.CollectSuccessJumpManager", "com.ss.android.ugc.aweme.feed.widget.CollectSuccessJumpManager", "jumpPersonalCollectTab", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Boolean;ZILjava/lang/String;)V", "0");
    }
}
