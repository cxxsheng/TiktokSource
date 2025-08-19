package X;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;

/* renamed from: X.0tQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669240tQl {
    public static ViewModelProvider LIZ(Fragment fragment, ViewModelStoreOwner viewModelStoreOwner) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            Application application = activity.getApplication();
            if (application != null) {
                return new ViewModelProvider(viewModelStoreOwner.getViewModelStore(), ViewModelProvider.AndroidViewModelFactory.getInstance(application));
            }
            throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }

    public static ViewModelProvider LIZJ(FragmentActivity fragmentActivity, ViewModelStoreOwner viewModelStoreOwner, ViewModelProvider.Factory factory) {
        if (fragmentActivity.getApplication() != null) {
            return new ViewModelProvider(viewModelStoreOwner.getViewModelStore(), factory);
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    public static ViewModelProvider LIZIZ(Fragment fragment, ViewModelStoreOwner viewModelStoreOwner, ViewModelProvider.Factory factory) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            if (activity.getApplication() != null) {
                return new ViewModelProvider(viewModelStoreOwner.getViewModelStore(), factory);
            }
            throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }
}
