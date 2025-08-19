package X;

import androidx.paging.PageResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.1AJD, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AJD<T> {
    public final int LIZ;
    public final C1AJ8 LIZIZ;
    public final C1AJF<T> LIZJ;
    public Executor LJ;
    public final Object LIZLLL = new Object();
    public boolean LJFF = false;

    public final boolean LIZ() {
        if (this.LIZIZ.LJII()) {
            LIZIZ(PageResult.LJFF);
            return true;
        }
        return false;
    }

    public final void LIZIZ(final PageResult<T> pageResult) {
        Executor executor;
        synchronized (this.LIZLLL) {
            if (!this.LJFF) {
                this.LJFF = true;
                executor = this.LJ;
            } else {
                throw new IllegalStateException("callback.onResult already called, cannot call again.");
            }
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: X.1AJE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1AJD c1ajd = this.b;
                    c1ajd.LIZJ.LIZ(c1ajd.LIZ, pageResult);
                }
            });
        } else {
            this.LIZJ.LIZ(this.LIZ, pageResult);
        }
    }

    public static void LIZJ(int i, int i2, List list) {
        if (i >= 0) {
            if (list.size() + i <= i2) {
                if (list.size() == 0 && i2 > 0) {
                    throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
                }
                return;
            }
            throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
        }
        throw new IllegalArgumentException("Position must be non-negative");
    }

    public C1AJD(C1AJ8 c1aj8, int i, Executor executor, C1AJF<T> c1ajf) {
        this.LIZIZ = c1aj8;
        this.LIZ = i;
        this.LJ = executor;
        this.LIZJ = c1ajf;
    }
}
