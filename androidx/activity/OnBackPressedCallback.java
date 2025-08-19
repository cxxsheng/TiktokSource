package androidx.activity;

import X.InterfaceC773780UGv;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes46.dex */
public abstract class OnBackPressedCallback {
    public CopyOnWriteArrayList<InterfaceC773780UGv> mCancellables = new CopyOnWriteArrayList<>();
    public boolean mEnabled;

    public abstract void handleOnBackPressed();

    public final boolean isEnabled() {
        return this.mEnabled;
    }

    public final void remove() {
        Iterator<InterfaceC773780UGv> it = this.mCancellables.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    public final void setEnabled(boolean z) {
        this.mEnabled = z;
    }

    public void addCancellable(InterfaceC773780UGv interfaceC773780UGv) {
        this.mCancellables.add(interfaceC773780UGv);
    }

    public void removeCancellable(InterfaceC773780UGv interfaceC773780UGv) {
        this.mCancellables.remove(interfaceC773780UGv);
    }

    public OnBackPressedCallback(boolean z) {
        this.mEnabled = z;
    }
}
