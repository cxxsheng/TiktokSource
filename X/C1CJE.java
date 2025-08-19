package X;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;

/* renamed from: X.1CJE, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CJE implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, C1CJG {
    public final C1CJJ a;
    public AlertDialog b;
    public C1CJF c;

    @Override // X.C1CJG
    public final boolean LIZ(C1CJJ c1cjj) {
        return false;
    }

    public C1CJE(C1CJJ c1cjj) {
        this.a = c1cjj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.onCloseMenu(this.a, true);
    }

    @Override // X.C1CJG
    public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
        AlertDialog alertDialog;
        if ((z || c1cjj == this.a) && (alertDialog = this.b) != null) {
            alertDialog.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C1CJJ c1cjj = this.a;
        C1CJF c1cjf = this.c;
        if (c1cjf.f == null) {
            c1cjf.f = new C1CJD(c1cjf);
        }
        c1cjj.performItemAction(c1cjf.f.getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null && (keyDispatcherState2 = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (keyDispatcherState = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.a.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.a.performShortcut(i, keyEvent, 0);
    }
}
