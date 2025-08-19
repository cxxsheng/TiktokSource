package androidx.compose.ui.platform;

import X.C0FQX;
import X.C0FQY;
import X.C0FQZ;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import androidx.core.os.HandlerCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes54.dex */
public final class AndroidUiDispatcher extends CoroutineDispatcher {
    public static final Lazy<CoroutineContext> k = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(36));
    public static final C0FQZ l = new ThreadLocal<CoroutineContext>() { // from class: X.0FQZ
        @Override // java.lang.ThreadLocal
        public final CoroutineContext initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                AndroidUiDispatcher androidUiDispatcher = new AndroidUiDispatcher(choreographer, HandlerCompat.LIZ(looperMyLooper));
                return androidUiDispatcher.plus(androidUiDispatcher.j);
            }
            "no Looper on this thread".toString();
            throw new IllegalStateException("no Looper on this thread");
        }
    };
    public final Choreographer a;
    public final Handler b;
    public boolean g;
    public boolean h;
    public final C0FQX j;
    public final Object c = new Object();
    public final ArrayDeque<Runnable> d = new ArrayDeque<>();
    public List<Choreographer.FrameCallback> e = new ArrayList();
    public List<Choreographer.FrameCallback> f = new ArrayList();
    public final C0FQY i = new C0FQY(this);

    public final Runnable LIZJ() {
        Runnable runnableRemoveFirstOrNull;
        synchronized (this.c) {
            runnableRemoveFirstOrNull = this.d.removeFirstOrNull();
        }
        return runnableRemoveFirstOrNull;
    }

    public final void LIZLLL() {
        boolean z;
        do {
            Runnable runnableLIZJ = LIZJ();
            while (runnableLIZJ != null) {
                runnableLIZJ.run();
                runnableLIZJ = LIZJ();
            }
            synchronized (this.c) {
                if (this.d.isEmpty()) {
                    z = false;
                    this.g = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    public AndroidUiDispatcher(Choreographer choreographer, Handler handler) {
        this.a = choreographer;
        this.b = handler;
        this.j = new C0FQX(choreographer, this);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public final void mo3551dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        synchronized (this.c) {
            this.d.addLast(runnable);
            if (!this.g) {
                this.g = true;
                this.b.post(this.i);
                if (!this.h) {
                    this.h = true;
                    this.a.postFrameCallback(this.i);
                }
            }
        }
    }
}
