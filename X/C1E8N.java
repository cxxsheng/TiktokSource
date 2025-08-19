package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import java.io.PrintWriter;

/* renamed from: X.1E8N, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E8N extends C1E92<FragmentActivity> implements ViewModelStoreOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, InterfaceC790590Ut4 {
    public final /* synthetic */ FragmentActivity e;

    @Override // X.C1E92
    public final FragmentActivity LJ() {
        return this.e;
    }

    @Override // X.C1E92
    public final void LJIIIZ() {
        this.e.supportInvalidateOptionsMenu();
    }

    @Override // androidx.activity.result.ActivityResultRegistryOwner
    public final C1E8X getActivityResultRegistry() {
        return this.e.getActivityResultRegistry();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.e.mFragmentLifecycleRegistry;
    }

    @Override // androidx.activity.OnBackPressedDispatcherOwner
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.e.getOnBackPressedDispatcher();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.e.getViewModelStore();
    }

    @Override // X.C1E92
    public final LayoutInflater LJFF() {
        return this.e.getLayoutInflater().cloneInContext(this.e);
    }

    @Override // X.C1E92
    public final boolean LJII() {
        return !this.e.isFinishing();
    }

    @Override // X.C1E92, X.AbstractC2258381DKv
    public final boolean LIZIZ() {
        Window window = this.e.getWindow();
        if (window != null && window.peekDecorView() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1E8N(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.e = fragmentActivity;
    }

    @Override // X.C1E92, X.AbstractC2258381DKv
    public final View LIZ(int i) {
        return this.e.findViewById(i);
    }

    @Override // X.C1E92
    public final boolean LJIIIIZZ(String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(this.e, str);
    }

    @Override // X.InterfaceC790590Ut4
    public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
        this.e.onAttachFragment(fragment);
    }

    @Override // X.C1E92
    public final void LIZLLL(PrintWriter printWriter, String[] strArr) {
        this.e.dump("  ", null, printWriter, strArr);
    }
}
