package androidx.paging;

import X.AbstractC620810OGm;
import X.C1AJA;
import X.C1AJB;
import X.C1AJC;
import X.C1AJD;
import X.C1AJM;
import X.C620800OGl;
import X.C621190OHy;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes42.dex */
public abstract class PageKeyedDataSource<Key, Value> extends C1AJC<Key, Value> {
    public final Object LIZJ = new Object();
    public Key LIZLLL = null;
    public Key LJ = null;

    /* loaded from: classes7.dex */
    public static abstract class LoadInitialCallback<Key, Value> {
        public abstract void LIZ(Object obj, Object obj2, List list);

        public abstract void onResult(List<Value> list, int i, int i2, Key key, Key key2);
    }

    @Override // X.C1AJC
    public final Object LJIIL(int i) {
        return null;
    }

    @Override // X.C1AJC
    public final boolean LJIILIIL() {
        return false;
    }

    public abstract void LJIILJJIL(AbstractC620810OGm abstractC620810OGm, C620800OGl c620800OGl);

    public abstract void LJIILL(C1AJB c1ajb, C620800OGl c620800OGl);

    public abstract void LJIILLIIL(C621190OHy<Key> c621190OHy, LoadInitialCallback<Key, Value> loadInitialCallback);

    public final void LJIIZILJ(Key key) {
        synchronized (this.LIZJ) {
            this.LIZLLL = key;
        }
    }

    @Override // X.C1AJC
    public final void LJIIIZ(int i, int i2, Executor executor, C1AJM c1ajm) {
        Key key;
        synchronized (this.LIZJ) {
            key = this.LIZLLL;
        }
        if (key != null) {
            LJIILJJIL(new C1AJB(this, 1, executor, c1ajm), new C620800OGl(key, i2));
        } else {
            c1ajm.LIZ(1, PageResult.LJ);
        }
    }

    @Override // X.C1AJC
    public final void LJIIJ(int i, int i2, Executor executor, C1AJM c1ajm) {
        Key key;
        synchronized (this.LIZJ) {
            key = this.LJ;
        }
        if (key != null) {
            LJIILL(new C1AJB(this, 2, executor, c1ajm), new C620800OGl(key, i2));
        } else {
            c1ajm.LIZ(2, PageResult.LJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1AJC
    public final void LJIIJJI(Object obj, final int i, int i2, boolean z, Executor executor, C1AJM c1ajm) {
        C1AJA c1aja = new C1AJA(this, z, c1ajm);
        LJIILLIIL(new Object(i) { // from class: X.0OHy
            public final int LIZ;

            {
                this.LIZ = i;
            }
        }, c1aja);
        C1AJD<Value> c1ajd = c1aja.LIZ;
        synchronized (c1ajd.LIZLLL) {
            c1ajd.LJ = executor;
        }
    }
}
