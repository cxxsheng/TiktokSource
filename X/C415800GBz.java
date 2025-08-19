package X;

import com.GlobalProxyLancet;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* renamed from: X.0GBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415800GBz implements CoroutineScope {
    public static final C415800GBz b = new C415800GBz();
    public static final C0GC0 c = new C0GC0(CoroutineExceptionHandler.Key);
    public final /* synthetic */ GlobalScope a = GlobalScope.INSTANCE;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.coroutines.CoroutineContext] */
    public static Job LIZ(C415800GBz c415800GBz, CoroutineDispatcher coroutineDispatcher, Function2 block, int i) {
        CoroutineStart start;
        CoroutineDispatcher context = coroutineDispatcher;
        if ((i & 1) != 0) {
            context = c.plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        }
        if ((i & 2) != 0) {
            start = CoroutineStart.DEFAULT;
        } else {
            start = null;
        }
        c415800GBz.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNull(c415800GBz, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
        return BuildersKt.launch(c415800GBz, context, start, block);
    }
}
