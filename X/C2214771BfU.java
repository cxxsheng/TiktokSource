package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import dagger.internal.Preconditions;

/* renamed from: X.1BfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214771BfU {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Fragment fragment) {
        InterfaceC2214751BfS interfaceC2214751BfS;
        Preconditions.LIZIZ(fragment, "fragment");
        Fragment parentFragment = fragment;
        while (true) {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment != 0) {
                if (parentFragment instanceof InterfaceC2214751BfS) {
                    interfaceC2214751BfS = (InterfaceC2214751BfS) parentFragment;
                    break;
                }
            } else {
                FragmentActivity activity = fragment.getActivity();
                if (activity instanceof InterfaceC2214751BfS) {
                    interfaceC2214751BfS = (InterfaceC2214751BfS) activity;
                } else if (activity.getApplication() instanceof InterfaceC2214751BfS) {
                    interfaceC2214751BfS = (InterfaceC2214751BfS) activity.getApplication();
                } else {
                    throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
                }
            }
        }
        InterfaceC777600UVn<Object> interfaceC777600UVnAndroidInjector = interfaceC2214751BfS.androidInjector();
        Preconditions.LIZ(interfaceC777600UVnAndroidInjector, interfaceC2214751BfS.getClass());
        interfaceC777600UVnAndroidInjector.LJIILIIL();
    }
}
