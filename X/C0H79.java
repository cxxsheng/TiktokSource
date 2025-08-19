package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.authorize.VerifyActivity;
import com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0H79, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H79 {
    public static boolean LIZ(JSONObject jSONObject, final Activity activity, int i) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || TextUtils.equals(jSONObject.optString("message"), "success") || activity == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return false;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("error_code");
        if (i == 0) {
            if (iOptInt == 2000) {
                final Intent intent = new Intent(activity, (Class<?>) VerifyActivity.class);
                intent.putExtra("verify_type", 1024);
                intent.putExtra("req_code", 2048);
                C0VO9.LIZLLL(new Runnable() { // from class: X.0H74
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 2048);
                    }
                });
            } else if (iOptInt == 2001) {
                final Intent intent2 = new Intent(activity, (Class<?>) DYBindMobileActivity.class);
                intent2.putExtra("req_code", 1024);
                C0VO9.LIZLLL(new Runnable() { // from class: X.0H75
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent2, 1024);
                    }
                });
            } else {
                if (iOptInt != 2002) {
                    return false;
                }
                final Intent intent3 = new Intent(activity, (Class<?>) VerifyActivity.class);
                intent3.putExtra("verify_type", 2048);
                intent3.putExtra("req_code", 3072);
                C0VO9.LIZLLL(new Runnable() { // from class: X.0H76
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent3, 3072);
                    }
                });
            }
            return true;
        }
        if (i == 2) {
            String strOptString = jSONObjectOptJSONObject.optString("verify_mobile");
            String strOptString2 = jSONObjectOptJSONObject.optString("shark_ticket");
            String strOptString3 = jSONObjectOptJSONObject.optString("profile_key");
            if (iOptInt == 2000) {
                final Intent intent4 = new Intent(activity, (Class<?>) VerifyActivity.class);
                intent4.putExtra("verify_type", 3072);
                intent4.putExtra("shark_ticket", strOptString2);
                intent4.putExtra("req_code", 2049);
                C0VO9.LIZLLL(new Runnable() { // from class: X.0H77
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent4, 2049);
                    }
                });
                return true;
            }
            if (iOptInt == 2001) {
                DmtToast.makeNeutralToast(activity.getApplicationContext(), R.string.__res_0x7f110def).show();
                final Intent intent5 = new Intent(activity, (Class<?>) DYBindMobileActivity.class);
                intent5.putExtra("profile_key", strOptString3);
                intent5.putExtra("ENTER_REASON", "auth_login");
                intent5.putExtra("req_code", 1025);
                C0VO9.LIZLLL(new Runnable() { // from class: X.0H78
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent5, 1025);
                    }
                });
                return true;
            }
            if (iOptInt == 2002) {
                final Intent intent6 = new Intent(activity, (Class<?>) VerifyActivity.class);
                intent6.putExtra("verify_type", 4096);
                intent6.putExtra("shark_ticket", strOptString2);
                intent6.putExtra("phone", strOptString);
                intent6.putExtra("req_code", 3073);
                C0VO9.LIZLLL(new Runnable() { // from class: X.0H7A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent6, 3073);
                    }
                });
                return true;
            }
        }
        return false;
    }
}
