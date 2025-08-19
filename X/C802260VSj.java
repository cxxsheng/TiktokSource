package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802260VSj {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(View view) {
        Object tag;
        if (view != null) {
            tag = view.getTag(R.id.bg__res_0x7f0a0e02);
        } else {
            tag = null;
        }
        if (!(tag instanceof String)) {
            return null;
        }
        return (String) tag;
    }

    public static void LJ(boolean z) {
        String str;
        if (z) {
            str = "modify";
        } else {
            str = "default";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("nickname_repetition_popup_edit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "onTtDuplicateProfileEdit", "(Z)V", "0");
    }

    public static void LIZIZ(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "third_auth_bind_click";
        } else {
            str2 = "third_auth_unbind_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("auth_type", str);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "mobTPBindClick", "(ZLjava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("auth_type", str);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("button", action);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("third_auth_unbind_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "mobUnBindTPDialogBtnClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(int i, String errorInfo, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        if (z) {
            str = "modify";
        } else {
            str = "default";
        }
        if (z2) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("status", str2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_info", errorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("nickname_repetition_popup_edit_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "onTtDuplicateProfileResult", "(ZZILjava/lang/String;)V", "0");
    }

    public static void LIZJ(String str, String str2, boolean z, Integer num, String status) {
        String str3;
        String string;
        Intrinsics.checkNotNullParameter(status, "status");
        if (z) {
            str3 = "third_auth_bind_result";
        } else {
            str3 = "third_auth_unbind_result";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("auth_type", str);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("error_code", string);
        eventMapBuilderNewBuilder.appendParamIfNotNull("fail_info", str2);
        eventMapBuilderNewBuilder.appendParam("status", status);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "mobTPBindResult", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
