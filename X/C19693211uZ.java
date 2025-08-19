package X;

import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.11uZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19693211uZ {
    public final LinkedList<WeakReference<InterfaceC19693511uc>> LIZ = new LinkedList<>();
    public CompositeDisposable LIZIZ;

    public final void LIZ(boolean z) {
        CompositeDisposable compositeDisposable;
        if (z && this.LIZIZ == null) {
            compositeDisposable = new CompositeDisposable();
        } else {
            CompositeDisposable compositeDisposable2 = this.LIZIZ;
            if (compositeDisposable2 != null) {
                compositeDisposable2.dispose();
            }
            compositeDisposable = null;
        }
        this.LIZIZ = compositeDisposable;
        Iterator<WeakReference<InterfaceC19693511uc>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC19693511uc interfaceC19693511uc = it.next().get();
            if (interfaceC19693511uc != null) {
                interfaceC19693511uc.LIZJ(z);
            }
        }
    }

    public final void LIZIZ(boolean z) {
        CompositeDisposable compositeDisposable;
        if (z && this.LIZIZ == null) {
            compositeDisposable = new CompositeDisposable();
        } else {
            CompositeDisposable compositeDisposable2 = this.LIZIZ;
            if (compositeDisposable2 != null) {
                compositeDisposable2.dispose();
            }
            compositeDisposable = null;
        }
        this.LIZIZ = compositeDisposable;
        Iterator<WeakReference<InterfaceC19693511uc>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC19693511uc interfaceC19693511uc = it.next().get();
            if (interfaceC19693511uc != null) {
                interfaceC19693511uc.LIZ(z);
            }
        }
    }
}
