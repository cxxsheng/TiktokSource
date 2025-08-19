package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0VRL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(C801500VPl c801500VPl) {
        if (c801500VPl.LJIILJJIL) {
            return "vcd_account";
        }
        if (c801500VPl.LJIIJJI()) {
            return "dh_account";
        }
        if (c801500VPl.LJ() == 6) {
            return "biz_account";
        }
        return "dy_account";
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LIZIZ(String enterFrom, String clickPosition, String str, String source) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        eventMapBuilderNewBuilder.appendParam("login_panel_type", "halfscreen");
        eventMapBuilderNewBuilder.appendParam("source", source);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("select_user_id", str);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_switch_account", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "clickSwitchAccountEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL(String enterFrom, C801500VPl user, int i, Integer num, String str, String source) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("login_panel_type", "halfscreen");
        eventMapBuilderNewBuilder.appendParam("switch_account_type", LIZJ(user));
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("source", source);
        eventMapBuilderNewBuilder.appendParam("status", i);
        if (i == 0) {
            eventMapBuilderNewBuilder.appendParam("error_code", num);
            eventMapBuilderNewBuilder.appendParam("error_info", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_account_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "switchAccountResultEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LIZ(String enterFrom, int i, List<? extends JSONObject> userInfoList, int i2, int i3, int i4, int i5, int i6, boolean z, String enterMethod, String source) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(userInfoList, "userInfoList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("account_cnt", i);
        eventMapBuilderNewBuilder.appendParam("detail_info", new JSONArray((Collection) userInfoList));
        eventMapBuilderNewBuilder.appendParam("login_panel_type", "halfscreen");
        eventMapBuilderNewBuilder.appendParam("source", source);
        eventMapBuilderNewBuilder.appendParam("list_completed", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("vcd_account", i3);
        eventMapBuilderNewBuilder.appendParam("dy_account", i4);
        eventMapBuilderNewBuilder.appendParam("dh_account", i5);
        eventMapBuilderNewBuilder.appendParam("biz_account", i6);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        if (C0VVM.LIZ()) {
            eventMapBuilderNewBuilder.appendParam("notice_account_cnt", i2);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "accountShowEvent", "(Ljava/lang/String;ILjava/util/List;IIIIIZLjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
