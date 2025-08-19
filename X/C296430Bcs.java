package X;

import android.app.Activity;
import androidx.core.content.ContextCompat;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.school.ChooseSchoolDialog;
import com.ss.android.ugc.aweme.school.model.SchoolUserInfo;
import com.ss.android.ugc.aweme.school.report.ReportableObserver;
import kotlin.jvm.internal.ALambdaS14S2200000_6;
import kotlin.jvm.internal.ALambdaS88S1200000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296430Bcs {
    public static void LIZJ(long j) {
        Keva repo = Keva.getRepo("school_daily");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.get().userService().getCurUserId());
        sb.append("key_show_school_dialog");
        repo.storeLong(StringBuilderCache.release(sb), j);
    }

    public static void LIZ(Activity activity, String str, String str2) {
        if (!Intrinsics.areEqual(str, "message")) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//schoollife");
        smartRouteBuildRoute.withParam("school_id", str2);
        smartRouteBuildRoute.withParam("enter_from", "message");
        smartRouteBuildRoute.withParam("enter_method", "click_online_board_cell");
        smartRouteBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_school_daily", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.ChooseSchoolDialog", "com.ss.android.ugc.aweme.school.ChooseSchoolDialog$Companion", "openSchoolPage", "(Ljava/lang/String;Landroid/app/Activity;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(InterfaceC296260Bcb interfaceC296260Bcb, String from, Activity activity, String schoolId) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(schoolId, "schoolId");
        if (Intrinsics.areEqual(from, "message")) {
            ChooseSchoolDialog.Companion.getClass();
            ChooseSchoolDialog.enterFrom = "message";
            LIZ(activity, from, schoolId);
            return;
        }
        if (!Intrinsics.areEqual(from, "school_daily")) {
            return;
        }
        ChooseSchoolDialog.Companion.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva repo = Keva.getRepo("school_daily");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.get().userService().getCurUserId());
        sb.append("key_show_school_dialog");
        if (jCurrentTimeMillis - repo.getLong(StringBuilderCache.release(sb), 0L) < 259200000) {
            return;
        }
        ChooseSchoolDialog.enterFrom = "school_daily";
        if (ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_COARSE_LOCATION") != 0 && ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            z = false;
        } else {
            z = true;
        }
        interfaceC296260Bcb.LIZJ();
        final ALambdaS14S2200000_6 aLambdaS14S2200000_6 = new ALambdaS14S2200000_6(interfaceC296260Bcb, from, activity, schoolId, 1);
        final ALambdaS88S1200000_6 aLambdaS88S1200000_6 = new ALambdaS88S1200000_6(from, activity, interfaceC296260Bcb, 3);
        C1080620e7N.LIZIZ(z).subscribe(new ReportableObserver<SchoolUserInfo>(aLambdaS14S2200000_6, aLambdaS88S1200000_6) { // from class: X.0Bct
        });
    }
}
