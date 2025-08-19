package X;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Map;

/* renamed from: X.1AK1, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AK1<T> {
    public static final Object LJIIIZ = new Object();
    public final Object LIZ = new Object();
    public final C1899780zQb<Observer<? super T>, C1AK1<T>.d> LIZIZ = new C1899780zQb<>();
    public int LIZJ = 0;
    public boolean LIZLLL;
    public volatile Object LJ;
    public volatile Object LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public C1AK1() {
        Object obj = LJIIIZ;
        this.LJFF = obj;
        this.LJ = obj;
        this.LJI = -1;
    }

    public final void LJ(Observer<? super T> observer) {
        LIZ("removeObserver");
        C1AK1<T>.d dVarLIZLLL = this.LIZIZ.LIZLLL(observer);
        if (dVarLIZLLL == null) {
            return;
        }
        dVarLIZLLL.LIZIZ();
        dVarLIZLLL.LIZ(false);
    }

    /* renamed from: X.1AK1$d */
    public abstract class d {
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
            C1AK1 c1ak1 = C1AK1.this;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            int i2 = c1ak1.LIZJ;
            c1ak1.LIZJ = i + i2;
            if (!c1ak1.LIZLLL) {
                c1ak1.LIZLLL = true;
                while (true) {
                    try {
                        int i3 = c1ak1.LIZJ;
                        if (i2 == i3) {
                            break;
                        } else {
                            i2 = i3;
                        }
                    } finally {
                        c1ak1.LIZLLL = false;
                    }
                }
            }
            if (this.b) {
                C1AK1.this.LIZJ(this);
            }
        }

        public d(Observer<? super T> observer) {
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

    public final void LIZIZ(C1AK1<T>.d dVar) {
        if (!dVar.b) {
            return;
        }
        if (!dVar.LIZLLL()) {
            dVar.LIZ(false);
            return;
        }
        int i = dVar.c;
        int i2 = this.LJI;
        if (i >= i2) {
            return;
        }
        dVar.c = i2;
        dVar.a.onChanged((Object) this.LJ);
    }

    public final void LIZJ(C1AK1<T>.d dVar) {
        if (this.LJII) {
            this.LJIIIIZZ = true;
            return;
        }
        this.LJII = true;
        do {
            this.LJIIIIZZ = false;
            if (dVar != null) {
                LIZIZ(dVar);
                dVar = null;
            } else {
                C1899780zQb<Observer<? super T>, C1AK1<T>.d>.d dVarIteratorWithAdditions = this.LIZIZ.iteratorWithAdditions();
                while (dVarIteratorWithAdditions.hasNext()) {
                    LIZIZ((d) ((Map.Entry) dVarIteratorWithAdditions.next()).getValue());
                    if (this.LJIIIIZZ) {
                        break;
                    }
                }
            }
        } while (this.LJIIIIZZ);
        this.LJII = false;
    }

    public final void LIZLLL(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        LIZ("observe");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        C1AK4 c1ak4 = new C1AK4(this, lifecycleOwner, observer);
        C1AK1<T>.d dVarLIZ = this.LIZIZ.LIZ(observer, c1ak4);
        if (dVarLIZ != null) {
            if (dVarLIZ.LIZJ(lifecycleOwner)) {
            } else {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
        } else {
            lifecycleOwner.getLifecycle().addObserver(c1ak4);
        }
    }
}
