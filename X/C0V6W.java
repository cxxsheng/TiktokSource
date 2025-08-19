package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: X.0V6W, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6W {
    public static C0V5O LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (C0V5O) new ViewModelProvider(fragmentActivity).get(C0V5O.class);
        }
        return null;
    }

    public static MediatorLiveData LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return ((C0V5O) new ViewModelProvider(fragmentActivity).get(C0V5O.class)).a;
        }
        return null;
    }
}
