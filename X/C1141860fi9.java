package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fi9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141860fi9 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str) {
        if (str == null || Intrinsics.areEqual(str, "gold") || !Intrinsics.areEqual(str, "rmb")) {
            return 0;
        }
        return 1;
    }

    public static void LIZLLL(int i) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("is_jump_tab_task", i);
        eventMapBuilder.appendParam("enter_from", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("big_red_to_tab_task", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "sendBigRedPacketToTaskTab", "(ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(String reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        eventMapBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("big_red_packet_error", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "sendBigRedPacketResultError", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, int i2, String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("exist_url", i);
        eventMapBuilder.appendParam("result", i2);
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("big_red_packet_login_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "sendBigRedPacketLoginResult", "(IILjava/lang/String;)V", "0");
    }

    public static void LJ(String enterFrom, String requestFrom, boolean z, long j, int i, String errorMsg, C824140WEn c824140WEn, int i2) {
        int iLIZIZ;
        String strLJIIJJI;
        Integer numLJIIJ;
        int iIntValue = 0;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        String str = "";
        if ((i2 & 32) != 0) {
            errorMsg = "";
        }
        String strLIZJ = null;
        if ((i2 & 64) != 0) {
            c824140WEn = null;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("request_from", requestFrom);
        eventMapBuilder.appendParam("is_success", z ? 1 : 0);
        eventMapBuilder.appendParam("duration", j);
        eventMapBuilder.appendParam("error_code", i);
        eventMapBuilder.appendParam("error_msg", errorMsg);
        if (c824140WEn != null) {
            iLIZIZ = c824140WEn.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        eventMapBuilder.appendParam("reward_amount", iLIZIZ);
        if (c824140WEn != null) {
            strLIZJ = c824140WEn.LIZJ();
        }
        eventMapBuilder.appendParam("reward_type", LIZ(strLIZJ));
        if (c824140WEn != null && (numLJIIJ = c824140WEn.LJIIJ()) != null) {
            iIntValue = numLJIIJ.intValue();
        }
        eventMapBuilder.appendParam("landing_type", iIntValue);
        if (c824140WEn != null && (strLJIIJJI = c824140WEn.LJIIJJI()) != null) {
            str = strLJIIJJI;
        }
        eventMapBuilder.appendParam("landing_url", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_done_redpack_request", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "sendDoneRedPackRequestEvent", "(Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;Lcom/ss/android/ugc/aweme/model/RedPacketAward;)V", "0");
    }

    public static void LJII(String stage, String str, Integer num, Integer num2, Boolean bool, boolean z, int i, int i2, int i3, int i4, String errorMsg) {
        int iIntValue;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("stage", stage);
        eventMapBuilder.appendParam("launch_duration", jCurrentTimeMillis);
        eventMapBuilder.appendParam("launch_times", Feed0VVManagerUtils.LIZ());
        eventMapBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        int iIntValue2 = -99;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -99;
        }
        eventMapBuilder.appendParam("flash_sale_type", iIntValue);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        eventMapBuilder.appendParam("style", iIntValue2);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        eventMapBuilder.appendParam("need_close_animation", Boolean.valueOf(zBooleanValue));
        eventMapBuilder.appendParam("is_compensate", Boolean.valueOf(z));
        eventMapBuilder.appendParam("is_first_launch", Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() ? 1 : 0);
        eventMapBuilder.appendParam("last_stage_duration", i);
        eventMapBuilder.appendParam("total_duration", i2);
        eventMapBuilder.appendParam("request_time", i3);
        eventMapBuilder.appendParam("error_code", i4);
        eventMapBuilder.appendParam("error_msg", errorMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_big_red_packet_event", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "sendEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;ZIIIILjava/lang/String;)V", "0");
    }

    public static void LJFF(String stage, String reason, String str, Integer num, Integer num2, Boolean bool, boolean z, int i, int i2, int i3, int i4, String errorMsg, String popRefuseReason) {
        int iIntValue;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(popRefuseReason, "popRefuseReason");
        long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("stage", stage);
        eventMapBuilder.appendParam("launch_duration", jCurrentTimeMillis);
        eventMapBuilder.appendParam("launch_times", Feed0VVManagerUtils.LIZ());
        eventMapBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        eventMapBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        int iIntValue2 = -99;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -99;
        }
        eventMapBuilder.appendParam("flash_sale_type", iIntValue);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        eventMapBuilder.appendParam("style", iIntValue2);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        eventMapBuilder.appendParam("need_close_animation", Boolean.valueOf(zBooleanValue));
        eventMapBuilder.appendParam("is_compensate", Boolean.valueOf(z));
        eventMapBuilder.appendParam("is_first_launch", Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() ? 1 : 0);
        eventMapBuilder.appendParam("last_stage_duration", i);
        eventMapBuilder.appendParam("total_duration", i2);
        eventMapBuilder.appendParam("request_time", i3);
        eventMapBuilder.appendParam("error_code", i4);
        eventMapBuilder.appendParam("error_msg", errorMsg);
        eventMapBuilder.appendParam("pop_refuse_reason", popRefuseReason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_big_red_packet_error", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "sendErrorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;ZIIIILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
