package X;

import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0doj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1069060doj {
    public SharePackage LIZIZ;
    public Dialog LIZJ;
    public DialogFragment LIZLLL;
    public int LIZ = -1;
    public HashMap<String, Object> LJ = new HashMap<>();

    public Dialog LIZ() {
        return this.LIZJ;
    }

    public final SharePackage LIZIZ() {
        SharePackage sharePackage = this.LIZIZ;
        if (sharePackage != null) {
            return sharePackage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharePackage");
        return null;
    }

    public void LIZLLL(Dialog dialog) {
        this.LIZJ = dialog;
    }

    public final <T extends ViewModel> T LIZJ(Class<T> modelClass, Fragment fragment) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (fragment == null) {
            DialogFragment dialogFragment = this.LIZLLL;
            if (dialogFragment != null && dialogFragment.isAdded()) {
                return (T) ViewModelProviders.of(dialogFragment).get(modelClass);
            }
            return null;
        }
        if (fragment.isAdded()) {
            return (T) ViewModelProviders.of(fragment).get(modelClass);
        }
        return null;
    }
}
