package com.bytedance.android.live.core.utils;

import X.C1478810oTc;
import X.C1621630sBy;
import X.C826620WOb;
import X.C828450WVc;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.uikit.dialog.AlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes25.dex */
public class ExceptionUtils {
    public static boolean shouldShowBindPhone(Exception exc) {
        if (!(exc instanceof ApiServerException) || ((ApiException) exc).getErrorCode() != 20047) {
            return false;
        }
        return true;
    }

    public static void handleException(Context context, Throwable th) {
        handleException(context, th, C1621630sBy.LJJIII(R.string.__res_0x7f11949d));
    }

    public static void handleExceptionWithOutCustom(Context context, Throwable th) throws Resources.NotFoundException {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11949d);
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() != 20006) {
                String prompt = apiServerException.getPrompt();
                String alert = apiServerException.getAlert();
                if (!apiServerException.isBlockNotice()) {
                    if (!TextUtils.isEmpty(alert)) {
                        displayAlert(context, alert, context.getResources().getString(R.string.__res_0x7f11945d));
                        return;
                    } else if (!TextUtils.isEmpty(prompt)) {
                        C1478810oTc.LIZIZ(context, prompt);
                        return;
                    } else {
                        ToastUtil.centerToast(strLJJIII);
                        return;
                    }
                }
                return;
            }
        }
        ToastUtil.centerToast(strLJJIII);
    }

    public static void showPopupToast(Context context, String str) {
        if (context == null) {
            return;
        }
        C826620WOb c826620WOb = new C826620WOb(context);
        c826620WOb.LIZIZ.setVisibility(8);
        if (!StringUtils.isEmpty(str)) {
            c826620WOb.LIZJ.setText(str);
            QmiHandler.removeCallbacks2(c826620WOb.LJ, c826620WOb.LJFF);
            try {
                if (c826620WOb.LIZ.isShowing()) {
                    c826620WOb.LIZ.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.uik.toa.pop5", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                c826620WOb.LIZ.getWindow().setGravity(17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c826620WOb.LIZ);
                c826620WOb.LJ.postDelayed(c826620WOb.LJFF, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.uik.toa.pop5", "stoa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void handleException(Context context, Throwable th, int i) throws Resources.NotFoundException {
        if (i <= 0) {
            i = R.string.__res_0x7f11949d;
        }
        handleException(context, th, C1621630sBy.LJJIII(i));
    }

    public static void displayAlert(Context context, String str, String str2) throws Resources.NotFoundException {
        if (context == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        String string = context.getResources().getString(R.string.__res_0x7f1194a9);
        C828450WVc c828450WVc = builder.LIZ;
        c828450WVc.LIZIZ = string;
        c828450WVc.LIZJ = str;
        builder.LIZIZ(str2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
    }

    public static void handleException(Context context, Throwable th, String str) throws Resources.NotFoundException {
        if (th != null && context != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                String prompt = apiServerException.getPrompt();
                String alert = apiServerException.getAlert();
                if (!apiServerException.isBlockNotice()) {
                    if (!TextUtils.isEmpty(alert)) {
                        displayAlert(context, alert, context.getResources().getString(R.string.__res_0x7f11945d));
                        return;
                    } else if (!TextUtils.isEmpty(prompt)) {
                        C1478810oTc.LIZIZ(context, prompt);
                        return;
                    } else {
                        C1478810oTc.LIZIZ(context, str);
                        return;
                    }
                }
                return;
            }
            C1478810oTc.LIZIZ(context, str);
        }
    }

    public static void throwError(int i, RequestError requestError, Extra extra, String str, String str2) throws CustomApiServerException {
        throwError(i, requestError, GsonProtectorUtils.toJson(GsonHelper.get(), extra), str, str2);
    }

    public static void throwError(int i, RequestError requestError, String str, String str2, String str3) throws CustomApiServerException {
        if (requestError == null) {
            requestError = new RequestError();
            requestError.prompts = C1621630sBy.LJJIII(R.string.__res_0x7f11949d);
        }
        CustomApiServerException customApiServerException = new CustomApiServerException(i, requestError.url, str2, str3);
        customApiServerException.setErrorMsg(requestError.message);
        customApiServerException.setPrompt(requestError.prompts);
        customApiServerException.setAlert(requestError.alert);
        customApiServerException.setBlockNotice(requestError.isBlockNotice());
        customApiServerException.setExtra(str);
        throw customApiServerException;
    }
}
