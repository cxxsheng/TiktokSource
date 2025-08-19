package X;

import androidx.lifecycle.CoroutineLiveData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* renamed from: X.097c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23617097c<T> {
    public final CoroutineLiveData<T> LIZ;
    public final Function2<InterfaceC2323308wm<T>, Continuation<? super Unit>, Object> LIZIZ;
    public final long LIZJ;
    public final CoroutineScope LIZLLL;
    public final Function0<Unit> LJ;
    public Job LJFF;
    public Job LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C23617097c(CoroutineLiveData<T> liveData, Function2<? super InterfaceC2323308wm<T>, ? super Continuation<? super Unit>, ? extends Object> block, long j, CoroutineScope scope, Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        this.LIZ = liveData;
        this.LIZIZ = block;
        this.LIZJ = j;
        this.LIZLLL = scope;
        this.LJ = onDone;
    }
}
