package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_assistant.ablity.XTTLogIdInterceptor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137930fbo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String str, boolean z) {
        String str2;
        if (!C016Y.LIZ()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str2);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_assistant_task_page_anchor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "mobAssistantTaskPageAnchor$main_frame_release", "(ZLjava/lang/String;)V", "0");
    }

    public static void LIZIZ(String status, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(status, "status");
        if (!C016Y.LIZ()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str2);
        eventMapBuilderNewBuilder.appendParam("status", status);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_assistant_request_pitaya", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "mobAssistantRequestPitaya$main_frame_release", "(Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    public static void LIZJ(boolean z, String str, C1136690fZo c1136690fZo) {
        String str2;
        String strLIZ;
        String str3;
        String strLJ;
        String str4;
        C1137940fbp c1137940fbpLJIIIIZZ;
        C1137940fbp c1137940fbpLJIIIIZZ2;
        C1137050faO c1137050faOLJ;
        if (!C016Y.LIZ()) {
            return;
        }
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        String str5 = "";
        if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
            str2 = "bottom";
        } else if (!iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
            str2 = "";
        } else {
            str2 = "top_right";
        }
        Integer numLIZLLL = null;
        if (c1136690fZo != null && (c1137050faOLJ = c1136690fZo.LJ()) != null) {
            strLIZ = c1137050faOLJ.LIZ();
        } else {
            strLIZ = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
            str3 = "complex";
        } else {
            str3 = "simple";
        }
        if (c1136690fZo != null && (c1137940fbpLJIIIIZZ2 = c1136690fZo.LJIIIIZZ()) != null) {
            numLIZLLL = c1137940fbpLJIIIIZZ2.LIZLLL();
        }
        String strValueOf = String.valueOf(numLIZLLL);
        if (c1136690fZo == null || (c1137940fbpLJIIIIZZ = c1136690fZo.LJIIIIZZ()) == null || (strLJ = c1137940fbpLJIIIIZZ.LJ()) == null) {
            strLJ = "";
        }
        String str6 = XTTLogIdInterceptor.a;
        if (str6 == null) {
            str6 = "";
        }
        if (c1136690fZo != null && Intrinsics.areEqual(c1136690fZo.LJIILJJIL(), Boolean.TRUE)) {
            str5 = "quit_retain_scene";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", str2);
        eventMapBuilderNewBuilder.appendParam("type", str3);
        eventMapBuilderNewBuilder.appendParam("task_id", strValueOf);
        eventMapBuilderNewBuilder.appendParam("log_id", str6);
        eventMapBuilderNewBuilder.appendParam("task_name", strLJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", str5);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str4);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_assistant_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "mobAssistantShowEvent$main_frame_release", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/dylite_assistant/model/DyliteAssistantModel;)V", "0");
    }

    public static void LIZ(String str, String str2, Boolean bool, boolean z) {
        String str3;
        String str4;
        if (!C016Y.LIZ()) {
            return;
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                str3 = "pitaya";
            } else {
                str3 = LiveAudienceAvatarConfig.DEFAULT;
            }
        } else {
            str3 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str4);
        eventMapBuilderNewBuilder.appendParam("request_type", str3);
        eventMapBuilderNewBuilder.appendParam("error_code", str);
        eventMapBuilderNewBuilder.appendParam("error_msg", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_assistant_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantTechMobHelper", "mobAssistantRequestEvent$main_frame_release", "(ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
