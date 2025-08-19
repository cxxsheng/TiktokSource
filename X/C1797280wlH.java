package X;

import Y.ADListenerS435S0200000_35;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1797280wlH implements InterfaceC1797330wlM {
    public static final C1797290wlI Companion = new Object() { // from class: X.0wlI
    };
    public final FragmentActivity activity;
    public final BdpDialogFragment dialogFragment;
    public boolean firstShow;
    public DialogInterface.OnDismissListener mOriginDismissListener;
    public InterfaceC1797300wlJ mServiceDismissListener;
    public final int priority;
    public long timestamp;

    public boolean getFirstShow() {
        return this.firstShow;
    }

    @Override // X.InterfaceC1797330wlM
    public int getPriority() {
        return this.priority;
    }

    @Override // X.InterfaceC1797330wlM
    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // X.InterfaceC1797330wlM
    public void onHide() {
        Dialog dialog = this.dialogFragment.getDialog();
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // X.InterfaceC1797330wlM
    public boolean isShowing() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = this.dialogFragment.getDialog();
        if (dialog == null || !dialog.isShowing() || (window = dialog.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || !viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isShown()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1797330wlM
    public final void onShow() {
        if (getFirstShow()) {
            handleDismissListener(this.dialogFragment);
        }
        try {
            onDialogShow(getFirstShow());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.po.bdp96", "os", "java/lang/Throwable", ProfileManager.VERSION);
            callDismiss(this.dialogFragment.getDialog());
            AppBrandLogger.eWithThrowable("bdp.popup.task.bdp-dialog-fragment", "onDialogShow error", th);
        }
    }

    @Override // X.InterfaceC1797330wlM
    public void setFirstShow(boolean z) {
        this.firstShow = z;
    }

    @Override // X.InterfaceC1797330wlM
    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    @Override // X.InterfaceC1797330wlM
    public final void bindServiceListener(InterfaceC1797300wlJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mServiceDismissListener = listener;
    }

    @Override // java.lang.Comparable
    public int compareTo(InterfaceC1797330wlM interfaceC1797330wlM) {
        return C1797320wlL.LIZ(this, interfaceC1797330wlM);
    }

    private final void handleDismissListener(BdpDialogFragment bdpDialogFragment) {
        this.mOriginDismissListener = bdpDialogFragment.getCustomDismissListener();
        bdpDialogFragment.setCustomDismissListener(new ADListenerS435S0200000_35(this, bdpDialogFragment, 0));
    }

    public void onDialogShow(boolean z) {
        if (z) {
            this.dialogFragment.show(this.activity.getSupportFragmentManager(), "");
            return;
        }
        Dialog dialog = this.dialogFragment.getDialog();
        if (dialog == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
    }

    public final void callDismiss(Dialog dialog) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setVisibility(0);
        }
        InterfaceC1797300wlJ interfaceC1797300wlJ = this.mServiceDismissListener;
        if (interfaceC1797300wlJ != null) {
            interfaceC1797300wlJ.LIZ(this);
        }
        DialogInterface.OnDismissListener onDismissListener = this.mOriginDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    public C1797280wlH(BdpDialogFragment dialogFragment, FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.dialogFragment = dialogFragment;
        this.activity = activity;
        this.priority = i;
        this.firstShow = true;
    }
}
