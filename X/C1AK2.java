package X;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.1AK2, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AK2<T> {
    public static final Object LJIIIZ = new Object();
    public final Object LIZ = new Object();
    public final C1899780zQb<Observer<? super T>, C1AK2<T>.b> LIZIZ = new C1899780zQb<>();
    public int LIZJ = 0;
    public boolean LIZLLL;
    public volatile Object LJ;
    public volatile Object LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final T LIZLLL() {
        T t2 = (T) this.LJ;
        if (t2 != LJIIIZ) {
            return t2;
        }
        return null;
    }

    public C1AK2() {
        Object obj = LJIIIZ;
        this.LJFF = obj;
        this.LJ = obj;
        this.LJI = -1;
    }

    /* renamed from: X.1AK2$b */
    public abstract class b {
        public final Observer<? super T> a;
        public boolean b;
        public int c = -1;

        public void LIZIZ() {
        }

        public boolean LIZJ(LifecycleOwner lifecycleOwner) {
            return false;
        }

        public abstract boolean LIZLLL();

        public final void LIZ(boolean z) {
            int i;
            if (z == this.b) {
                return;
            }
            this.b = z;
            C1AK2 c1ak2 = C1AK2.this;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = c1ak2.LIZJ;
            c1ak2.LIZJ = i + i2;
            if (!c1ak2.LIZLLL) {
                c1ak2.LIZLLL = true;
                while (true) {
                    try {
                        int i3 = c1ak2.LIZJ;
                        if (i2 == i3) {
                            break;
                        } else {
                            i2 = i3;
                        }
                    } finally {
                        c1ak2.LIZLLL = false;
                    }
                }
            }
            if (this.b) {
                C1AK2.this.LIZJ(this, true);
            }
        }

        public b(Observer<? super T> observer) {
            this.a = observer;
        }
    }

    public static void LIZ(String str) {
        if (ArchTaskExecutor.getInstance().LIZIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot invoke ");
        sb.append(str);
        sb.append(" on a background thread");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(C1AK2<T>.b bVar, boolean z) {
        if (!z || !bVar.b) {
            return;
        }
        if (!bVar.LIZLLL()) {
            bVar.LIZ(false);
            return;
        }
        int i = bVar.c;
        int i2 = this.LJI;
        if (i >= i2) {
            return;
        }
        bVar.c = i2;
        bVar.a.onChanged((Object) this.LJ);
    }

    public final void LIZJ(C1AK2<T>.b bVar, boolean z) {
        if (this.LJII) {
            this.LJIIIIZZ = true;
            return;
        }
        this.LJII = true;
        do {
            this.LJIIIIZZ = false;
            if (bVar != null) {
                LIZIZ(bVar, z);
                bVar = null;
            } else {
                C1899780zQb<Observer<? super T>, C1AK2<T>.b>.d dVarIteratorWithAdditions = this.LIZIZ.iteratorWithAdditions();
                while (dVarIteratorWithAdditions.hasNext()) {
                    LIZIZ((b) ((Map.Entry) dVarIteratorWithAdditions.next()).getValue(), z);
                    if (this.LJIIIIZZ) {
                        break;
                    }
                }
            }
        } while (this.LJIIIIZZ);
        this.LJII = false;
    }

    public final void LJ(Fragment fragment, Observer observer) {
        LIZ("observe");
        if (fragment.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        C1AK3 c1ak3 = new C1AK3(this, fragment, observer);
        C1AK2<T>.b bVarLIZ = this.LIZIZ.LIZ(observer, c1ak3);
        if (bVarLIZ != null) {
            if (bVarLIZ.LIZJ(fragment)) {
            } else {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
        } else {
            fragment.getLifecycle().addObserver(c1ak3);
        }
    }
}
