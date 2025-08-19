package X;

import Y.ACListenerS204S0000000_19;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;

/* renamed from: X.0Vyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819600Vyl {
    public static void LIZ(Context context, Throwable th) {
        int errorCode;
        if (th == null) {
            return;
        }
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() != 2155 && (errorCode = apiServerException.getErrorCode()) != 3070 && errorCode != 3071 && errorCode != 3072) {
                if (errorCode == 8) {
                    if (context != null) {
                        return;
                    } else {
                        return;
                    }
                }
                if (errorCode == 1001) {
                    try {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(apiServerException.getErrorMsg());
                        builder.setPositiveButton(R.string.__res_0x7f11647a, new ACListenerS204S0000000_19(2));
                        builder.show();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.ExceptionUtils", "hexc", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                if (errorCode != 2003 && errorCode != 2004 && context != null) {
                    if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                        DmtToast.makeNegativeToast(context, apiServerException.getPrompt()).show();
                        return;
                    }
                    if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        DmtToast.makeNegativeToast(context, apiServerException.getErrorMsg()).show();
                        return;
                    } else if (apiServerException.getErrorCode() == 100) {
                        DmtToast.makeNegativeToast(context, R.string.__res_0x7f111637).show();
                        return;
                    } else {
                        DmtToast.makeNegativeToast(context, R.string.__res_0x7f110af3).show();
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (context != null) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f110af3).show();
        }
    }
}
