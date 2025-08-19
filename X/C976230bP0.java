package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0bP0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976230bP0 {
    public static C977960bRn LIZ(Fragment fragment) {
        ViewModelProvider viewModelProviderOf;
        if (fragment != null && fragment.getActivity() != null && (viewModelProviderOf = ViewModelProviders.of(fragment)) != null) {
            return (C977960bRn) viewModelProviderOf.get(C977960bRn.class);
        }
        return null;
    }
}
