package Y;

import X.C07RS;
import X.C07RT;
import X.C1426630n7S;
import X.C1621630sBy;
import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.view.View;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.opengame.control.OpenPlatformControlService;
import com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportDialog;
import com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportSubmitDialog;
import com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialogV1;
import com.bytedance.android.live.broadcastgame.opengame.service.ReportService;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.livesdk.chatroom.ui.setting.BroadcastVideoWindowSettingItem;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ADListenerS434S0200000_30 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$7(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        ((C1426630n7S) aDListenerS434S0200000_30.l0).finishWithResult((JSONObject) aDListenerS434S0200000_30.l1);
    }

    public static final void onDismiss$0(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        ((OpenPlatformControlService) aDListenerS434S0200000_30.l0).LJ();
        Disposable disposable = ((OpenPlatformControlService.OpenCertificateManager) aDListenerS434S0200000_30.l1).LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void onDismiss$1(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        if (((OpenGameReportSubmitDialog) aDListenerS434S0200000_30.l0).getExitCode() == 0) {
            ((OpenGameReportDialog) aDListenerS434S0200000_30.l1).dismiss();
        }
        ((OpenGameReportDialog) aDListenerS434S0200000_30.l1).submitDialog = null;
    }

    public static final void onDismiss$2(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        if (((com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportSubmitDialog) aDListenerS434S0200000_30.l0).getExitCode() == 0) {
            ((com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialog) aDListenerS434S0200000_30.l1).finish();
        }
    }

    public static final void onDismiss$3(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        if (((com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportSubmitDialog) aDListenerS434S0200000_30.l0).getExitCode() == 0) {
            ((com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportSubmitDialog) aDListenerS434S0200000_30.l0).dismiss();
        }
        ((OpenGameReportDialogV1) aDListenerS434S0200000_30.l1).submitDialog = null;
    }

    public static final void onDismiss$4(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        if (((OpenGameReportDialogV1) aDListenerS434S0200000_30.l0).getExitCode() == 0) {
            ((ReportService) aDListenerS434S0200000_30.l1).b.getRuntime().LJIIIZ(null);
        }
    }

    public static final void onDismiss$8(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        BroadcastVideoWindowSettingItem broadcastVideoWindowSettingItem = (BroadcastVideoWindowSettingItem) aDListenerS434S0200000_30.l0;
        if (broadcastVideoWindowSettingItem.r) {
            C07RS.LIZ(broadcastVideoWindowSettingItem, (C07RT) aDListenerS434S0200000_30.l1, false);
        }
    }

    public static final void onDismiss$6(ADListenerS434S0200000_30 aDListenerS434S0200000_30, DialogInterface dialogInterface) {
        ((ToolbarOpenPlatformBehavior) aDListenerS434S0200000_30.l0).LJI(C1621630sBy.LJJIII(R.string.__res_0x7f11a6dc));
        View view = ((ToolbarOpenPlatformBehavior) aDListenerS434S0200000_30.l0).f5727t;
        if (view != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(AnimatorUtilsKt.scaleAnimatorOf(view, 0.1f).setDuration(500L), AnimatorUtilsKt.scaleAnimatorOf(view, 1.0f).setDuration(500L));
            animatorSet.start();
        }
        ((IBroadcastService) aDListenerS434S0200000_30.l1).markPopupShown(15);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onDismiss$5(Y.ADListenerS434S0200000_30 r6, android.content.DialogInterface r7) {
        /*
            java.lang.Object r4 = r6.l0
            com.bytedance.android.live.broadcastgame.opengame.view.InteractivePlayStartIntroLynxDialog r4 = (com.bytedance.android.live.broadcastgame.opengame.view.InteractivePlayStartIntroLynxDialog) r4
            X.0o4y r0 = r4.LIZLLL
            X.0o6B r0 = r0.LIZ()
            if (r0 == 0) goto L92
            java.lang.String r1 = r0.LIZIZ()
        L10:
            r5 = 1
            if (r1 == 0) goto L28
            com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
            r0.getClass()
            boolean r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LJIIIZ(r1)
            if (r0 == 0) goto L28
        L1e:
            java.lang.Object r0 = r6.l1
            X.0o6M r0 = (X.InterfaceC1464390o6M) r0
            if (r0 == 0) goto L27
            r0.onDismiss()
        L27:
            return
        L28:
            boolean r0 = r4.LJII
            if (r0 != 0) goto L6f
            X.0o4y r0 = r4.LIZLLL
            X.0o6B r0 = r0.LIZ()
            boolean r0 = X.C1467060oAf.LJI(r0)
            java.lang.String r1 = "dismiss"
            if (r0 == 0) goto L69
            X.0o8P r0 = X.C1465660o8P.LIZIZ
            r0.LJ(r1)
        L3f:
            com.bytedance.android.livesdk.log.LiveTraceLogger r0 = com.bytedance.android.livesdk.log.LiveTraceLogger.inst()
            r0.getClass()
            java.lang.String r1 = "InteractivePlayStartIntroLynxDialog"
            java.lang.String r0 = "用户手动dismiss dialog"
            X.AbstractC212611182c.LIZ(r1, r0)
            X.07aL r0 = X.C1462970o44.P
            r0.getClass()
            X.0o44 r0 = X.C1929407aL.LIZ()
            if (r0 == 0) goto L63
            X.0s4A r1 = r0.ql1()
            if (r1 == 0) goto L63
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZ(r0)
        L63:
            io.reactivex.disposables.CompositeDisposable r0 = r4.LJFF
            r0.dispose()
            goto L1e
        L69:
            X.0o6x r0 = r4.LJ
            r0.LIZIZ(r1)
            goto L3f
        L6f:
            X.07aL r0 = X.C1462970o44.P
            r0.getClass()
            X.0o44 r3 = X.C1929407aL.LIZ()
            if (r3 == 0) goto L63
            X.0alE r2 = r3.E
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1462970o44.Q
            r0 = 14
            r0 = r1[r0]
            java.lang.Object r1 = r2.LIZ(r3, r0)
            X.0s4A r1 = (X.InterfaceC1616790s4A) r1
            if (r1 == 0) goto L63
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.LIZ(r0)
            goto L63
        L92:
            r1 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ADListenerS434S0200000_30.onDismiss$5(Y.ADListenerS434S0200000_30, android.content.DialogInterface):void");
    }

    public ADListenerS434S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
