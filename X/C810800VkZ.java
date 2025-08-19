package X;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810800VkZ {
    public static final /* synthetic */ int LIZ = 0;

    public static C1251120iYN LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
        Intrinsics.checkNotNull(currentActivity);
        C1252820ib7 c1252820ib7LJII = routeMonitorManager.LJII(currentActivity);
        if (c1252820ib7LJII != null) {
            return c1252820ib7LJII.LJJIFFI;
        }
        return null;
    }

    public static void LIZIZ(String activityName, String enterFrom, String buttonName) {
        String str;
        String queryParameter;
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        try {
            C1251120iYN c1251120iYNLIZ = LIZ();
            String str2 = "";
            if (c1251120iYNLIZ == null || (str = c1251120iYNLIZ.LJ) == null) {
                str = "";
            }
            Uri uri = Uri.parse(str);
            if (uri != null && (queryParameter = uri.getQueryParameter("gd_label")) != null) {
                str2 = queryParameter;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activity_name", activityName);
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("url", str);
            jSONObject.put("gd_label", str2);
            jSONObject.put("button_name", buttonName);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("advertising_popup_click", jSONObject, "com.bytedance.android.ug.legacy.material.normal.MaterialNormalizeMobHelper", "com.bytedance.android.ug.legacy.material.normal.MaterialNormalizeMobHelper", "mobAdvertisingPopupClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.nor.MaterialNormalizeMobHelper", "mobAdvertisingPopupClick", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
