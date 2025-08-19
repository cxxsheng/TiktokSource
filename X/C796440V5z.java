package X;

import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.ui.dialog.NonMainlandDialog;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;

/* renamed from: X.0V5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796440V5z {
    public static PhoneNumberUtil.PhoneNumber LJIILJJIL;
    public static String LJIILL;
    public Activity LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ = true;
    public String LJIIIZ;
    public NonMainlandDialog LJIIJ;
    public NonMainlandDialog LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;

    public final String LIZ() {
        int i = this.LJIILIIL;
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                return "";
            }
            return "binding";
        }
        return "login";
    }

    public final void LIZLLL() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", LIZ());
        c793650Uy0.LJFF("click_btn", LJIILL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("overseas_user_verify_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.service.interceptor.NonMainlandInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.NonMainlandInterceptor", "onOverseasUserVerifyClick", "()V", "0");
    }

    public final String LIZIZ(Context context) {
        int i;
        if (context == null) {
            return null;
        }
        if (this.LJIIL == 1) {
            i = R.string.__res_0x7f116355;
        } else {
            i = R.string.__res_0x7f116356;
        }
        return context.getString(i);
    }

    public final void LIZJ(int i) {
        String str;
        int i2 = this.LJIILIIL;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        str = "";
                    } else {
                        str = "phone_rebind";
                    }
                } else {
                    str = "phone_bind";
                }
            } else {
                str = "password_login";
            }
        } else {
            str = "sms_login";
        }
        C0VHP.LJIILJJIL(i, this.LIZJ, str);
    }

    public final void LJ(String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", LIZ());
        c793650Uy0.LJFF("verify_channel", str);
        c793650Uy0.LJFF("result", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_response", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.service.interceptor.NonMainlandInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.NonMainlandInterceptor", "onVerifyResponse", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final Task LJFF(String str, String str2, boolean z) {
        BaseAccountFlowFragment baseAccountFlowFragmentD4;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Activity activity = this.LIZ;
        if (!(activity instanceof BaseAccountFlowActivity) || (baseAccountFlowFragmentD4 = ((BaseAccountFlowActivity) activity).d4()) == null) {
            taskCompletionSource.LIZJ(new Pair(Boolean.FALSE, null));
        } else {
            HashMap map = new HashMap();
            if (z) {
                map.put("ignore_overseas_user_verify", ProfileManager.VERSION);
            }
            if (!TextUtils.isEmpty(str)) {
                map.put("auth_ticket", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                map.put(Scene.SCENE_SERVICE, str2);
            }
            if (PhoneRelatedRequestUseSaaSOpt.LIZ()) {
                taskCompletionSource.LIZJ(new Pair(Boolean.TRUE, "flag_account_saas_need_resend"));
            } else {
                NetworkHelper.LJJIJLIJ(baseAccountFlowFragmentD4, this.LJII, this.LJFF, map).doOnSuccess(new AConsumerS106S0100000_19(taskCompletionSource, 104)).doOnComplete(new AActionS583S0100000_19(taskCompletionSource, 97)).LJIIL();
            }
        }
        return taskCompletionSource.getTask();
    }
}
