package X;

import X.C1EAB;
import android.database.Cursor;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* renamed from: X.1EA8, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EA8<D> extends MutableLiveData<D> implements C1EAF<D> {
    public final int a;
    public final Bundle b;
    public final C1EAA<D> c;
    public LifecycleOwner d;
    public C1EAC<D> e;
    public C1EAA<D> f;

    public final void LIZIZ() {
        LifecycleOwner lifecycleOwner = this.d;
        C1EAC<D> c1eac = this.e;
        if (lifecycleOwner != null && c1eac != null) {
            super.removeObserver(c1eac);
            observe(lifecycleOwner, c1eac);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void onInactive() {
        C1EAA<D> c1eaa = this.c;
        c1eaa.LIZLLL = false;
        c1eaa.LIZ();
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        C1EAA<D> c1eaa = this.c;
        c1eaa.LIZLLL = true;
        c1eaa.LJFF = false;
        c1eaa.LJ = false;
        C1EA9 c1ea9 = (C1EA9) c1eaa;
        Cursor cursor = c1ea9.LJIIZILJ;
        if (cursor != null) {
            c1ea9.LJI(cursor);
        }
        boolean z = c1ea9.LJI;
        c1ea9.LJI = false;
        c1ea9.LJII |= z;
        if (z || c1ea9.LJIIZILJ == null) {
            c1ea9.LIZ();
            c1ea9.LJIIIZ = new C1EAB.a();
            c1ea9.LJ();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #");
        sb.append(this.a);
        sb.append(" : ");
        C1262260iqL.LIZ(sb, this.c);
        sb.append("}}");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super D> observer) {
        super.removeObserver(observer);
        this.d = null;
        this.e = null;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(D d) {
        super.setValue(d);
        C1EAA<D> c1eaa = this.f;
        if (c1eaa != null) {
            c1eaa.LIZJ();
            c1eaa.LJFF = true;
            c1eaa.LIZLLL = false;
            c1eaa.LJ = false;
            c1eaa.LJI = false;
            c1eaa.LJII = false;
            this.f = null;
        }
    }

    public final C1EAA<D> LIZ(boolean z) {
        this.c.LIZ();
        this.c.LJ = true;
        C1EAC<D> c1eac = this.e;
        if (c1eac != null) {
            removeObserver(c1eac);
            if (z && c1eac.c) {
                c1eac.b.LIZ();
            }
        }
        C1EAA<D> c1eaa = this.c;
        C1EAF<D> c1eaf = c1eaa.LIZIZ;
        if (c1eaf != null) {
            if (c1eaf == this) {
                c1eaa.LIZIZ = null;
                if ((c1eac == null || c1eac.c) && !z) {
                    return c1eaa;
                }
                c1eaa.LIZJ();
                c1eaa.LJFF = true;
                c1eaa.LIZLLL = false;
                c1eaa.LJ = false;
                c1eaa.LJI = false;
                c1eaa.LJII = false;
                return this.f;
            }
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        throw new IllegalStateException("No listener register");
    }

    public C1EA8(int i, Bundle bundle, C1EAA<D> c1eaa, C1EAA<D> c1eaa2) {
        this.a = i;
        this.b = bundle;
        this.c = c1eaa;
        this.f = c1eaa2;
        if (c1eaa.LIZIZ == null) {
            c1eaa.LIZIZ = this;
            c1eaa.LIZ = i;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }
}
