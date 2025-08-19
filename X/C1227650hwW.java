package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.swipe.DragSwipeType;
import com.ss.android.ugc.aweme.swipe.QuitType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227650hwW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(FragmentActivity fragmentActivity, String previousActivityClassName, String enterFrom) throws JSONException {
        String simpleName;
        Intrinsics.checkNotNullParameter(previousActivityClassName, "previousActivityClassName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (fragmentActivity != null) {
            simpleName = fragmentActivity.getClass().getSimpleName();
        } else {
            simpleName = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("previous_activity", previousActivityClassName);
            jSONObject.put("current_activity", simpleName);
            jSONObject.put("enter_from", enterFrom);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.swi.SwipeBackEventUtils", "reportPreviousActivityDestroy", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1AS4.LIZIZ.LIZLLL("SwipeBackEventUtils", "hp_swipe_back_activity_destroy: categoryJson=" + jSONObject);
        ApmAgent.monitorEvent("hp_swipe_back_activity_destroy", jSONObject, null, null);
    }

    public static void LIZ(String preActivityClassName, String fromPage, DragSwipeType dragSwipeType, QuitType quitType, Pair pair) {
        int i;
        String str;
        String str2;
        String strRQ;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(preActivityClassName, "preActivityClassName");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        Intrinsics.checkNotNullParameter(quitType, "quitType");
        if (dragSwipeType == null) {
            i = -1;
        } else {
            i = C1227800hwl.LIZ[dragSwipeType.ordinal()];
        }
        if (i != -1) {
            if (i != 1) {
                if (i == 2) {
                    str = "zoom";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "drawer";
            }
        } else {
            str = "default";
        }
        int i2 = C1227800hwl.LIZIZ[quitType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    str2 = "slide";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str2 = "click";
            }
        } else {
            str2 = "system_back";
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
            strRQ = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_id", strRQ);
        eventMapBuilderNewBuilder.appendParam("from_page", fromPage);
        eventMapBuilderNewBuilder.appendParam("to_page", preActivityClassName);
        eventMapBuilderNewBuilder.appendParam("quit_method", str2);
        eventMapBuilderNewBuilder.appendParam("animation_type", str);
        float fFloatValue2 = -1.0f;
        if (pair != null) {
            fFloatValue = ((Number) pair.getFirst()).floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        eventMapBuilderNewBuilder.appendParam("slide_x", Float.valueOf(fFloatValue));
        if (pair != null) {
            fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        }
        eventMapBuilderNewBuilder.appendParam("slide_y", Float.valueOf(fFloatValue2));
        eventMapBuilderNewBuilder.appendParam("screen_width", availableWindowSizeLJII.LIZJ);
        eventMapBuilderNewBuilder.appendParam("screen_height", availableWindowSizeLJII.LIZLLL);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1AS4.LIZIZ.LIZLLL("SwipeBackEventUtils", "hp_secondary_page_back_quit: " + mapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_secondary_page_back_quit", mapBuilder, "com.ss.android.ugc.aweme.swipe.SwipeBackEventUtils", "com.ss.android.ugc.aweme.swipe.SwipeBackEventUtils", "onActivityQuit", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/swipe/DragSwipeType;Lcom/ss/android/ugc/aweme/swipe/QuitType;Lkotlin/Pair;)V", "0");
    }

    public static void LIZJ(Activity activity, String enterFrom, boolean z, long j, boolean z2) throws JSONException {
        String simpleName;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Activity previousActivity = ActivityStack.getPreviousActivity(activity);
        String simpleName2 = "";
        if (previousActivity == null) {
            simpleName = "";
        } else {
            simpleName = previousActivity.getClass().getSimpleName();
        }
        if (activity != null) {
            simpleName2 = activity.getClass().getSimpleName();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("previous_activity", simpleName);
            jSONObject.put("current_activity", simpleName2);
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("is_success", z);
            jSONObject.put("is_timeout", z2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.swi.SwipeBackEventUtils", "reportSetTranslucentResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("duration_ms", j);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.swi.SwipeBackEventUtils", "reportSetTranslucentResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C1AS4.LIZIZ.LIZLLL("SwipeBackEventUtils", "hp_set_translucent_result: categoryJson=" + jSONObject + ", metricJson=" + jSONObject2);
        ApmAgent.monitorEvent("hp_set_translucent_result", jSONObject, jSONObject2, null);
    }
}
