package X;

import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;

/* renamed from: X.0VLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final /* synthetic */ class C800440VLj implements Continuation {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ String b;
    public final /* synthetic */ User c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ C800440VLj(Bundle bundle, User user, String str, boolean z) {
        this.a = bundle;
        this.b = str;
        this.c = user;
        this.d = z;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        boolean z;
        String str;
        String message;
        String strValueOf;
        Bundle bundle = this.a;
        String str2 = this.b;
        User userLIZ = this.c;
        boolean z2 = this.d;
        if (task.isFaulted()) {
            if (task.getError() instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) task.getError();
                strValueOf = String.valueOf(apiServerException.getErrorCode());
                message = apiServerException.getErrorMsg();
            } else {
                message = task.getError().getMessage();
                strValueOf = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshAwemeUser failed, errorCode: ");
            sb.append(strValueOf);
            sb.append(", errorMsg: ");
            sb.append(message);
            AccountLog.LIZJ("UserUtils", StringBuilderCache.release(sb));
        } else if (task.getResult() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshAwemeUser success, uid: ");
            sb2.append(((User) task.getResult()).getUid());
            AccountLog.LIZJ("UserUtils", StringBuilderCache.release(sb2));
        } else {
            AccountLog.LIZJ("UserUtils", "refreshAwemeUser failed, because of user == null");
        }
        if (!task.isFaulted() && task.getResult() != null) {
            z = true;
        } else {
            z = false;
        }
        int i = bundle.getInt("lite_user_info_demotion", -1);
        str2.getClass();
        if (!str2.equals("AuthSequenceManager_startLoginSuccess")) {
            if (str2.equals("AuthSequenceManager_startSwitchSuccess")) {
                str2 = "after_switch";
            }
        } else {
            str2 = "after_login";
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c793650Uy0.LJFF("status", str);
        c793650Uy0.LJFF("query_from", str2);
        c793650Uy0.LIZ(i, "demotion");
        c793650Uy0.LJFF("combine_ab", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("query_self_user_after_login", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.UserUtils", "com.ss.android.ugc.aweme.account.utils.UserUtils", "mobAwemeUserRequest", "(Lbolts/Task;Landroid/os/Bundle;Ljava/lang/String;)V", ProfileManager.VERSION);
        if (!task.isFaulted() && task.getResult() != null) {
            if (task.getResult() != null) {
                String str3 = UserManager.c;
                C0VMX.LIZ.LJIIIZ((User) task.getResult(), z2);
            }
            return bundle;
        }
        if (userLIZ == null) {
            String str4 = UserManager.c;
            String strLIZJ = C0VMX.LIZ.LIZJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("refreshAwemeUser() user = null, uid: ");
            sb3.append(strLIZJ);
            AccountLog.LIZIZ(StringBuilderCache.release(sb3));
            userLIZ = C0VMP.LJIIIIZZ.LIZ(strLIZJ);
        }
        String str5 = UserManager.c;
        C0VMX.LIZ.LJIIIZ(userLIZ, z2);
        return bundle;
    }
}
