package X;

import androidx.compose.runtime.LeftCompositionCancellationException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0EdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373270EdW implements InterfaceC2386311IMw {
    public final Function2<CoroutineScope, Continuation<? super Unit>, Object> a;
    public final CoroutineScope b;
    public Job c;

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        Job job = this.c;
        if (job != null) {
            job.cancel((CancellationException) new LeftCompositionCancellationException());
        }
        this.c = null;
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
        Job job = this.c;
        if (job != null) {
            job.cancel((CancellationException) new LeftCompositionCancellationException());
        }
        this.c = null;
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
        Job job = this.c;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, "Old job was still running!", null, 2, null);
        }
        this.c = BuildersKt__Builders_commonKt.launch$default(this.b, null, null, this.a, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C373270EdW(CoroutineContext coroutineContext, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.a = function2;
        this.b = CoroutineScopeKt.CoroutineScope(coroutineContext);
    }
}
