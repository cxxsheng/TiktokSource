package X;

import Y.ACListenerS539S0100000_10;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416830mre extends BaseStatefulMethod<Object, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C1295704vQ.LIZ(context.getContext());
        if (activityLIZ == null) {
            finishWithFailure();
            return;
        }
        if (C0HDE.LIZIZ(activityLIZ)) {
            finishWithSuccess();
            return;
        }
        try {
            ACListenerS539S0100000_10 aCListenerS539S0100000_10 = new ACListenerS539S0100000_10(activityLIZ, 5);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AlertDialog.Builder(activityLIZ).setTitle(R.string.__res_0x7f11af2a).setMessage(R.string.__res_0x7f11af2d).setPositiveButton(R.string.__res_0x7f11af2c, aCListenerS539S0100000_10).setNegativeButton(R.string.__res_0x7f11af2b, new DialogInterface.OnClickListener() { // from class: X.0mrf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).create());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.h.not7", "snocon13", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        finishWithFailure();
    }
}
