package Y;

import X.AnonymousClass1290;
import X.C12F0;
import X.C19805512Ug;
import X.C19816912Yq;
import android.content.DialogInterface;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.common.ui.DouyinBallLoadingAnimationView;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDialog;
import com.ss.android.ugc.aweme.ad_xplayer_impl.download.AdXPlayerInstallDialogController;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.update.UpdateManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public class ADListenerS720S0100000_39 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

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
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$4(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        ((AdXPlayerInstallDialogController) aDListenerS720S0100000_39.l0).LJI = null;
    }

    public static final void onDismiss$5(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        ((AdXPlayerInstallDialogController) aDListenerS720S0100000_39.l0).LJI = null;
    }

    public static final void onDismiss$6(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        ((LunaDownloadButton) aDListenerS720S0100000_39.l0).B = null;
    }

    public static final void onDismiss$7(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        ((Runnable) aDListenerS720S0100000_39.l0).run();
    }

    public ADListenerS720S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        ((GamePromoteCommentDetailAdapterV2) aDListenerS720S0100000_39.l0).q.invoke(Boolean.FALSE);
    }

    public static final void onDismiss$3(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        Function1<? super String, Unit> function1 = ((C19805512Ug) aDListenerS720S0100000_39.l0).LIZ;
        if (function1 != null) {
            function1.invoke("other");
        }
    }

    public static final void onDismiss$8(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        Runnable runnable = ((C19816912Yq) aDListenerS720S0100000_39.l0).LJIIIIZZ;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void onDismiss$9(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        Runnable runnable = ((C19816912Yq) aDListenerS720S0100000_39.l0).LJIIIIZZ;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void onDismiss$10(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        UpdateManager.LIZ.getClass();
        UpdateManager.LJIIIZ = false;
        C12F0 c12f0 = (C12F0) aDListenerS720S0100000_39.l0;
        if (c12f0 != null) {
            c12f0.onDialogDismiss();
        }
    }

    public static final void onDismiss$2(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        CGLynxDialog cGLynxDialog = (CGLynxDialog) aDListenerS720S0100000_39.l0;
        cGLynxDialog.isDialogClosed = true;
        AnonymousClass1290 dialogListener = cGLynxDialog.getDialogListener();
        if (dialogListener != null) {
            dialogListener.LIZ(((CGLynxDialog) aDListenerS720S0100000_39.l0).getDismissReason());
        }
    }

    public static final void onDismiss$1(ADListenerS720S0100000_39 aDListenerS720S0100000_39, DialogInterface dialogInterface) {
        DouyinBallLoadingAnimationView douyinBallLoadingAnimationView = ((DoubleBallLoadingDialog) aDListenerS720S0100000_39.l0).loadingView;
        if (douyinBallLoadingAnimationView != null) {
            douyinBallLoadingAnimationView.LIZIZ();
        }
        Function1<Boolean, Unit> onDismiss = ((DoubleBallLoadingDialog) aDListenerS720S0100000_39.l0).getOnDismiss();
        if (onDismiss != null) {
            onDismiss.invoke(Boolean.valueOf(((DoubleBallLoadingDialog) aDListenerS720S0100000_39.l0).cancelFromBackKey));
        }
    }
}
