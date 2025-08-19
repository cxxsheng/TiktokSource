package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dVW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057150dVW {
    @JvmStatic
    public static C1057310dVm LIZ(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return (C1057310dVm) ViewModelProviders.of(fragment).get(C1057310dVm.class);
        }
        return null;
    }
}
