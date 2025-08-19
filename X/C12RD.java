package X;

import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestartHintConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12RD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RD {
    public static final C12RD LIZ = new C12RD();

    public static void LIZ(final C671002cr callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C12RQ c12rq = (C12RQ) RestartHintConfig.LIZIZ.getValue();
        if (c12rq.LJ() <= 0) {
            new Exception("RestartHintConfig 配置错误");
            return;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        int iLJ = c12rq.LJ();
        boolean z = true;
        if (iLJ != 1) {
            if (iLJ != 2) {
                new Exception("RestartHintConfig 配置错误");
                return;
            }
            try {
                Intrinsics.checkNotNull(validTopActivity);
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(validTopActivity);
                duxAlertDialogBuilder.title(c12rq.LJFF());
                duxAlertDialogBuilder.cancelable(true);
                duxAlertDialogBuilder.message(c12rq.LIZLLL());
                duxAlertDialogBuilder.positiveButton(c12rq.LIZIZ(), new ALambdaS968S0100000_31(callback, (C0U1Y<Boolean>) 18));
                duxAlertDialogBuilder.negativeButton(c12rq.LIZ(), new ALambdaS968S0100000_31(callback, (C0U1Y<Boolean>) 19));
                if (c12rq.LIZJ() <= 0) {
                    z = false;
                }
                duxAlertDialogBuilder.cancelable(z);
                duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0qvI
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        dialogInterface.dismiss();
                        callback.LIZIZ(Boolean.FALSE);
                    }
                });
                duxAlertDialogBuilder.show();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.uti.res34", "res12hin", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        try {
            Intrinsics.checkNotNull(validTopActivity);
            C0X1P c0x1p = new C0X1P(validTopActivity);
            c0x1p.LJ(c12rq.LJFF(), c12rq.LIZLLL());
            String actionText = c12rq.LIZIZ();
            Intrinsics.checkNotNullParameter(actionText, "actionText");
            c0x1p.LJI = actionText;
            c0x1p.LJFF = 2;
            c0x1p.LJIIIZ = true;
            c0x1p.LIZJ(new ALambdaS915S0100000_31(callback, (C0U1Y<Boolean>) 173));
            c0x1p.LIZLLL(new ALambdaS915S0100000_31(callback, (C0U1Y<Boolean>) 174));
            c0x1p.LIZ().LIZIZ();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.uti.res34", "res12hin", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
