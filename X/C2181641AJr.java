package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181641AJr implements InterfaceC2181611AJo {
    @Override // X.InterfaceC2181611AJo
    public final void LIZ(SavedStateRegistryOwner owner) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (owner instanceof ViewModelStoreOwner) {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) owner).getViewModelStore();
            SavedStateRegistry savedStateRegistry = owner.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.keys().iterator();
            while (it.hasNext()) {
                ViewModel viewModel = viewModelStore.get(it.next());
                Intrinsics.checkNotNull(viewModel);
                C2181691AJw.LIZ(viewModel, savedStateRegistry, owner.getLifecycle());
            }
            if (!viewModelStore.keys().isEmpty()) {
                savedStateRegistry.LIZJ(C2181641AJr.class);
                return;
            }
            return;
        }
        "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString();
        throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
    }
}
