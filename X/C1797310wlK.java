package X;

import Y.ADListenerS435S0200000_35;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.minigame.merge.miniapp.titlemenu.more.AbsDialog;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797310wlK implements InterfaceC1797330wlM {
    public final Dialog a;
    public final int b;
    public long c;
    public boolean d;
    public InterfaceC1797300wlJ e;
    public DialogInterface.OnDismissListener f;

    @Override // X.InterfaceC1797330wlM
    public final int getPriority() {
        return this.b;
    }

    @Override // X.InterfaceC1797330wlM
    public final long getTimestamp() {
        return this.c;
    }

    @Override // X.InterfaceC1797330wlM
    public final void onHide() {
        this.a.hide();
    }

    @Override // X.InterfaceC1797330wlM
    public final boolean isShowing() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (!this.a.isShowing() || (window = this.a.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || !viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isShown()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1797330wlM
    public final void onShow() {
        if (this.d) {
            Dialog dialog = this.a;
            this.f = NoLeakDialog.tryGetDismissListener(dialog);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS435S0200000_35(this, dialog, 1));
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.a);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.po.dia25", "os", "java/lang/Throwable", ProfileManager.VERSION);
            LIZIZ(this.a);
            AppBrandLogger.eWithThrowable("bdp.popup.task.dialog", "onDialogShow error", th);
        }
    }

    @Override // X.InterfaceC1797330wlM
    public final void setFirstShow(boolean z) {
        this.d = false;
    }

    @Override // X.InterfaceC1797330wlM
    public final void setTimestamp(long j) {
        this.c = j;
    }

    @Override // X.InterfaceC1797330wlM
    public final void bindServiceListener(InterfaceC1797300wlJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC1797330wlM interfaceC1797330wlM) {
        return C1797320wlL.LIZ(this, interfaceC1797330wlM);
    }

    public C1797310wlK(AbsDialog dialog) {
        int i = C0JJS.LIZJ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.a = dialog;
        this.b = i;
        this.d = true;
    }

    public final void LIZIZ(Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = dialog.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setVisibility(0);
        }
        InterfaceC1797300wlJ interfaceC1797300wlJ = this.e;
        if (interfaceC1797300wlJ != null) {
            interfaceC1797300wlJ.LIZ(this);
        }
        DialogInterface.OnDismissListener onDismissListener = this.f;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }
}
