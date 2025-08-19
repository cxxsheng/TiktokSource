package X;

import Y.ARunnableS152S0200000_13;
import com.ss.android.ugc.bytex.async.stack.CoroutineHook;
import java.util.ArrayDeque;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* renamed from: X.0LWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548490LWi extends CoroutineDispatcher {
    public final C548500LWj a = new C548500LWj();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean isDispatchNeeded(CoroutineContext context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Dispatchers.getMain().getImmediate().isDispatchNeeded(context)) {
            return true;
        }
        C548500LWj c548500LWj = this.a;
        if (!c548500LWj.LIZIZ && c548500LWj.LIZ) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public final void mo3551dispatch(CoroutineContext context, Runnable block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        C548500LWj c548500LWj = this.a;
        c548500LWj.getClass();
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        if (!immediate.isDispatchNeeded(context) && !c548500LWj.LIZIZ && c548500LWj.LIZ) {
            if (((ArrayDeque) c548500LWj.LIZLLL).offer(block)) {
                c548500LWj.LIZ();
                return;
            } else {
                "cannot enqueue any more runnables".toString();
                throw new IllegalStateException("cannot enqueue any more runnables");
            }
        }
        CoroutineHook.dispatch(immediate, context, new ARunnableS152S0200000_13(c548500LWj, block, 0));
    }
}
