package X;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21646619gr extends C21646719gs {
    public final View LIZIZ;
    public final WindowInsetsController LIZJ;

    @Override // X.C21646719gs
    public final void LIZIZ() {
        View view;
        View view2 = this.LIZIZ;
        if (view2 != null && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) view2.getContext().getSystemService("input_method")).isActive();
        }
        WindowInsetsController windowInsetsController = this.LIZJ;
        if (windowInsetsController != null || ((view = this.LIZIZ) != null && (windowInsetsController = view.getWindowInsetsController()) != null)) {
            windowInsetsController.show(WindowInsets.Type.ime());
        } else {
            super.LIZIZ();
        }
    }

    @Override // X.C21646719gs
    public final void LIZ() {
        View view;
        View view2;
        WindowInsetsController windowInsetsController = this.LIZJ;
        if (windowInsetsController != null || ((view2 = this.LIZIZ) != null && (windowInsetsController = view2.getWindowInsetsController()) != null)) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: X.19gt
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i) {
                    boolean z;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if ((i & 8) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    atomicBoolean2.set(z);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.LIZIZ) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.LIZIZ.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
            return;
        }
        super.LIZ();
    }

    public C21646619gr(WindowInsetsController windowInsetsController) {
        super(null);
        this.LIZJ = windowInsetsController;
    }

    public C21646619gr(View view) {
        super(view);
        this.LIZIZ = view;
    }
}
