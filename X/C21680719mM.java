package X;

import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.original.Worker;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.19mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21680719mM extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ Worker a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21680719mM(CoroutineExceptionHandler.Key key, Worker worker) {
        super(key);
        this.a = worker;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Worker worker = this.a;
        worker.b.LIZJ.LIZ("Worker {} CoroutineScope error: {}", worker, th);
        PriorityCallback priorityCallback = this.a.b.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Worker ");
        sb.append(this.a);
        sb.append(" CoroutineScope error");
        priorityCallback.monitorError(StringBuilderCache.release(sb), th.toString());
    }
}
