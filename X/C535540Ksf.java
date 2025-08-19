package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0Ksf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535540Ksf {
    public final CopyOnWriteArrayList<InterfaceC535550Ksg> LIZ;
    public final CoroutineScope LIZIZ;
    public final ConcurrentHashMap<String, AtomicInteger> LIZJ;

    public C535540Ksf() {
        this(new CopyOnWriteArrayList());
    }

    public C535540Ksf(CopyOnWriteArrayList<InterfaceC535550Ksg> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(new C395520FVz(CoroutineExceptionHandler.Key)));
        this.LIZJ = new ConcurrentHashMap<>();
    }

    public final void LIZ(InterfaceC535550Ksg interfaceC535550Ksg) {
        int iIncrementAndGet;
        interfaceC535550Ksg.getTask().run();
        AtomicInteger atomicInteger = this.LIZJ.get(interfaceC535550Ksg.getId());
        if (atomicInteger != null) {
            iIncrementAndGet = atomicInteger.incrementAndGet();
        } else {
            iIncrementAndGet = 0;
        }
        interfaceC535550Ksg.LIZIZ();
        if (iIncrementAndGet >= 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Max time exceeded, id=");
            sb.append(interfaceC535550Ksg.getId());
            IMLog.i(StringBuilderCache.release(sb));
        }
    }
}
