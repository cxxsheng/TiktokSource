package Y;

import X.InterfaceC1828280xZH;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthdayMvViewModel;
import io.reactivex.disposables.Disposable;

/* loaded from: classes31.dex */
public class ADListenerS436S0200000_36 implements DialogInterface.OnDismissListener {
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
        }
    }

    public static final void onDismiss$1(ADListenerS436S0200000_36 aDListenerS436S0200000_36, DialogInterface dialogInterface) {
        BirthdayMvViewModel birthdayMvViewModel = (BirthdayMvViewModel) aDListenerS436S0200000_36.l0;
        birthdayMvViewModel.f = 0;
        birthdayMvViewModel.g = 0;
        ((Disposable) aDListenerS436S0200000_36.l1).dispose();
    }

    public static final void onDismiss$0(ADListenerS436S0200000_36 aDListenerS436S0200000_36, DialogInterface dialogInterface) {
        if (dialogInterface != null) {
            Fragment fragment = (Fragment) aDListenerS436S0200000_36.l0;
            DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS436S0200000_36.l1;
            if (!(fragment instanceof InterfaceC1828280xZH) && onDismissListener != null) {
                onDismissListener.onDismiss(dialogInterface);
            }
            if (fragment.getFragmentManager() == null) {
                fragment = null;
            }
            DialogFragment dialogFragment = (DialogFragment) fragment;
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    public ADListenerS436S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
