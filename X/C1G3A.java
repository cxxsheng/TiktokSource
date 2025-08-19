package X;

import com.bytedance.android.ec.window.base.common.taskgraph.collector.stub.ActionStub$execute$out$1;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.1G3A, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3A<IN, OUT> implements Function1<IN, OUT> {
    public final CoroutineContext a;
    public Function1<? super IN, ? extends OUT> b;
    public final Semaphore c = new Semaphore(0);
    public final AtomicReference<OUT> d = new AtomicReference<>();

    public C1G3A(CoroutineDispatcher coroutineDispatcher) {
        this.a = coroutineDispatcher;
    }

    @Override // kotlin.jvm.functions.Function1
    public final OUT invoke(IN in) throws InterruptedException {
        if (this.d.get() != null) {
            return this.d.get();
        }
        Function1<? super IN, ? extends OUT> function1 = this.b;
        if (function1 == null) {
            this.c.acquire();
            function1 = this.b;
        }
        CoroutineContext coroutineContext = this.a;
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        OUT out = (OUT) BuildersKt.runBlocking(coroutineContext, new ActionStub$execute$out$1(function1, in, null));
        this.d.set(out);
        return out;
    }
}
