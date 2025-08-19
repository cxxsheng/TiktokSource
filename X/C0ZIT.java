package X;

import android.view.View;
import androidx.lifecycle.ViewModel;
import java.lang.ref.WeakReference;

/* renamed from: X.0ZIT, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0ZIT extends ViewModel implements InterfaceC1177480gdb {
    public int a;
    public WeakReference<View> b;
    public boolean c;

    @Override // X.InterfaceC1177480gdb
    public int CP(int i) {
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public void ZU0() {
    }

    @Override // X.InterfaceC1177480gdb
    public void co0() {
    }

    public int ge() {
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public int mQ0() {
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public void PV() {
        Va();
    }

    @Override // X.InterfaceC1177480gdb
    public int ra() {
        return this.a;
    }

    @Override // X.InterfaceC1177480gdb
    public final View zW() {
        WeakReference<View> weakReference = this.b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC1177480gdb
    public final void Xb1(View view) {
        WeakReference<View> weakReference;
        if (view == null) {
            weakReference = null;
        } else {
            weakReference = new WeakReference<>(view);
        }
        this.b = weakReference;
    }
}
