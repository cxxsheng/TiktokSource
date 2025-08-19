package X;

import android.app.Activity;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQB {
    public final DuxAlertDialog LIZ;
    public final Context LIZIZ;
    public final /* synthetic */ DuxAlertDialog LIZJ;
    public final /* synthetic */ C0GQC LIZLLL;

    public final TextView LIZ() {
        return this.LIZJ.getMessageView();
    }

    public final void LIZIZ() {
        getClass();
        if (!this.LIZ.isShowing()) {
            Context context = this.LIZIZ;
            if (context instanceof Activity) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.di.cre27", "sec1sdi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C0GQB(DuxAlertDialog duxAlertDialog, Context context, C0GQC c0gqc) {
        this.LIZJ = duxAlertDialog;
        this.LIZLLL = c0gqc;
        this.LIZ = duxAlertDialog;
        this.LIZIZ = context;
    }
}
