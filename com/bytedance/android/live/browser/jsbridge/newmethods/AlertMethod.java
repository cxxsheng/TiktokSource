package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.C12NI;
import X.C1507740pEH;
import X.C1621630sBy;
import Y.ACListenerS555S0100000_31;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.AlertMethod;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes35.dex */
public final class AlertMethod extends BaseStatefulMethod<C12NI, C1507740pEH> {
    public AlertDialog a;

    /* loaded from: classes26.dex */
    public enum ActionType {
        CONFIRM,
        CANCEL,
        MASK
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        AlertDialog alertDialog = this.a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.a = null;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C12NI c12ni, CallContext callContext) {
        String strLJJIII;
        WindowManager.LayoutParams attributes;
        String strLJJIII2;
        C12NI c12ni2 = c12ni;
        AlertDialog.Builder builder = new AlertDialog.Builder(callContext.getContext());
        builder.setMessage(c12ni2.LIZIZ);
        if (!TextUtils.isEmpty(c12ni2.LIZ)) {
            builder.setTitle(c12ni2.LIZ);
        }
        if (TextUtils.isEmpty(c12ni2.LIZJ)) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a812);
        } else {
            strLJJIII = c12ni2.LIZJ;
        }
        builder.setPositiveButton(strLJJIII, new ACListenerS555S0100000_31(this, 0));
        if (c12ni2.LIZLLL) {
            if (TextUtils.isEmpty(c12ni2.LJ)) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            } else {
                strLJJIII2 = c12ni2.LJ;
            }
            builder.setNegativeButton(strLJJIII2, new ACListenerS555S0100000_31(this, 1));
        }
        AlertDialog alertDialogCreate = builder.create();
        this.a = alertDialogCreate;
        alertDialogCreate.setCanceledOnTouchOutside(c12ni2.LJFF);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this.a, new DialogInterface.OnCancelListener() { // from class: X.0pEI
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                AlertMethod alertMethod = this.a;
                alertMethod.getClass();
                alertMethod.finishWithResult(new C1507740pEH(false, AlertMethod.ActionType.MASK));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
        try {
            AlertDialog alertDialog = this.a;
            if (alertDialog != null && alertDialog.getWindow() != null && (attributes = this.a.getWindow().getAttributes()) != null) {
                attributes.width = (ScreenUtils.getScreenWidth() / 10) * 9;
                attributes.gravity = 17;
                this.a.getWindow().setAttributes(attributes);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.ale2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("alert_jsb_method_error", "alert jsb method resize dialog error");
        }
    }
}
