package X;

import android.content.Context;
import android.database.Cursor;
import android.os.SystemClock;
import androidx.core.os.OperationCanceledException;
import androidx.loader.content.ModernAsyncTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* renamed from: X.1EAB, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EAB<D> extends C1EAA<D> {
    public final Executor LJIIIIZZ;
    public volatile C1EAB<D>.a LJIIIZ;
    public volatile C1EAB<D>.a LJIIJ;

    public abstract void LIZLLL();

    public abstract D LJFF();

    /* renamed from: X.1EAB$a */
    public final class a extends ModernAsyncTask<Void, Void, D> implements Runnable {
        public CallbackRunnable _d_p;
        public final CountDownLatch i = new CountDownLatch(1);

        @Override // java.lang.Runnable
        public final void run() {
            C1EAB.this.LJ();
        }

        public a() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final Object LIZ(Void[] voidArr) {
            try {
                return C1EAB.this.LJFF();
            } catch (OperationCanceledException e) {
                if (this.d.get()) {
                    return null;
                }
                throw e;
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void LIZIZ(D d) {
            try {
                C1EAB c1eab = C1EAB.this;
                c1eab.getClass();
                Cursor cursor = (Cursor) d;
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                if (c1eab.LJIIJ == this) {
                    if (c1eab.LJII) {
                        c1eab.LIZIZ();
                    }
                    SystemClock.uptimeMillis();
                    c1eab.LJIIJ = null;
                    c1eab.LJ();
                }
            } finally {
                this.i.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void LIZJ(D d) {
            try {
                C1EAB c1eab = C1EAB.this;
                if (c1eab.LJIIIZ != this) {
                    Cursor cursor = (Cursor) d;
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    if (c1eab.LJIIJ == this) {
                        if (c1eab.LJII) {
                            c1eab.LIZIZ();
                        }
                        SystemClock.uptimeMillis();
                        c1eab.LJIIJ = null;
                        c1eab.LJ();
                    }
                } else if (c1eab.LJ) {
                    Cursor cursor2 = (Cursor) d;
                    if (cursor2 != null && !cursor2.isClosed()) {
                        cursor2.close();
                    }
                } else {
                    c1eab.LJII = false;
                    SystemClock.uptimeMillis();
                    c1eab.LJIIIZ = null;
                    ((C1EA9) c1eab).LJI((Cursor) d);
                }
            } finally {
                this.i.countDown();
            }
        }
    }

    public final void LJ() {
        if (this.LJIIJ == null && this.LJIIIZ != null) {
            this.LJIIIZ.getClass();
            C1EAB<D>.a aVar = this.LJIIIZ;
            Executor executor = this.LJIIIIZZ;
            if (aVar.c != ModernAsyncTask.Status.PENDING) {
                int i = C1EAE.LIZ[aVar.c.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("We should never reach this state");
                    }
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            aVar.c = ModernAsyncTask.Status.RUNNING;
            aVar.a.a = null;
            executor.execute(aVar.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EAB(Context context) {
        super(context);
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = ModernAsyncTask.f;
        this.LJIIIIZZ = transmitThreadPoolExecutor;
    }
}
