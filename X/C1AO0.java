package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStoreOwner;

/* renamed from: X.1AO0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AO0 {
    public static C1ATG LIZIZ(ViewModelStoreOwner viewModelStoreOwner) {
        return new C1ATG(viewModelStoreOwner.getViewModelStore(), new C1ATJ());
    }

    public static C1ATG LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity.getApplication() != null) {
            return new C1ATG(fragmentActivity.getViewModelStore(), new C1ATJ());
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }
}
