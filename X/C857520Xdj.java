package X;

import android.app.Activity;
import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857520Xdj extends ViewModelProviders {
    public static final C857520Xdj LIZ = new C857520Xdj();

    public static FragmentActivity LIZ(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }

    public static Application LIZIZ(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    public static void LIZJ(FragmentActivity activity, ViewModelStore viewModelStore) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelProviders.of(activity, new C0XE1(LIZIZ(activity), null, viewModelStore, 2)).get("CrossActivityViewModelContainer", C817040Vud.class);
    }

    public static ViewModelProvider LIZLLL(Fragment fragment, ViewModelProvider.Factory factory, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (z) {
            C0XE1 c0xe1 = new C0XE1(LIZIZ(LIZ(fragment)), factory, null, 4);
            ViewModelStore viewModelStore = fragment.getViewModelStore();
            Intrinsics.checkNotNull(viewModelStore);
            return new ViewModelProvider(((C817040Vud) new ViewModelProvider(viewModelStore, c0xe1, C389440F8p.LIZIZ).get("CrossActivityViewModelContainer", C817040Vud.class)).a, c0xe1, C389440F8p.LIZIZ);
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment, factory);
        Intrinsics.checkNotNull(viewModelProviderOf);
        return viewModelProviderOf;
    }

    public static ViewModelProvider LJ(FragmentActivity activity, ViewModelProvider.Factory factory, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (z) {
            C0XE1 c0xe1 = new C0XE1(LIZIZ(activity), factory, null, 4);
            ViewModelStore viewModelStore = activity.getViewModelStore();
            Intrinsics.checkNotNull(viewModelStore);
            return new ViewModelProvider(((C817040Vud) new ViewModelProvider(viewModelStore, c0xe1, C389440F8p.LIZIZ).get("CrossActivityViewModelContainer", C817040Vud.class)).a, c0xe1, C389440F8p.LIZIZ);
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity, factory);
        Intrinsics.checkNotNull(viewModelProviderOf);
        return viewModelProviderOf;
    }
}
