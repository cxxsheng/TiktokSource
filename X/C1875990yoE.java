package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0yoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875990yoE extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ Function2 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ C1875930yo8 c;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Function2 function2 = this.a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception: ");
        sb.append(th.getMessage());
        function2.invoke(new C1875980yoD(jCurrentTimeMillis, 3, 0, -88, StringBuilderCache.release(sb)), this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1875990yoE(CoroutineExceptionHandler.Key key, Function2 function2, long j, C1875930yo8 c1875930yo8) {
        super(key);
        this.a = function2;
        this.b = j;
        this.c = c1875930yo8;
    }
}
