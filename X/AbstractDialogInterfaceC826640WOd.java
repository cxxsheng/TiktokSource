package X;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog;

/* renamed from: X.0WOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractDialogInterfaceC826640WOd implements DialogInterface {
    public final Activity a;
    public boolean b;
    public boolean c;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract View LIZJ(Activity activity, FrameLayout frameLayout);

    public abstract void LIZLLL();

    @Override // android.content.DialogInterface
    public final void cancel() {
        dismiss();
    }

    public final void LJ() {
        Activity activity = this.a;
        if (activity != null && !activity.isFinishing()) {
            Activity activity2 = this.a;
            if (!(activity2 instanceof AbsActivity) || !((AbsActivity) activity2).isDestroyed2()) {
                BaseDialog.CustomBackPressedDialog customBackPressedDialog = ((BaseDialog) this).d;
                if (customBackPressedDialog == null || !customBackPressedDialog.isShowing()) {
                    LIZIZ();
                    boolean z = this.b;
                    BaseDialog baseDialog = (BaseDialog) this;
                    baseDialog.b = z;
                    BaseDialog.CustomBackPressedDialog customBackPressedDialog2 = baseDialog.d;
                    if (customBackPressedDialog2 != null) {
                        customBackPressedDialog2.setCancelable(z);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseDialog.d);
                }
            }
        }
    }

    @Override // android.content.DialogInterface
    public final void dismiss() {
        BaseDialog baseDialog;
        BaseDialog.CustomBackPressedDialog customBackPressedDialog;
        Activity activity = this.a;
        if (activity != null && !activity.isFinishing()) {
            Activity activity2 = this.a;
            if ((!(activity2 instanceof AbsActivity) || !((AbsActivity) activity2).isDestroyed2()) && (customBackPressedDialog = (baseDialog = (BaseDialog) this).d) != null && customBackPressedDialog.isShowing()) {
                baseDialog.d.dismissManually();
                LIZ();
            }
        }
    }

    public AbstractDialogInterfaceC826640WOd(Activity activity) {
        this.a = activity;
    }
}
