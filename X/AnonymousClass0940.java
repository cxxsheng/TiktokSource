package X;

import com.bytedance.locallife.tempo2.pipeline.task.DefaultExecutorsTaskDispatcher$submit$1;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0940, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0940 implements InterfaceC1869610ydw {
    public final CompletableJob LIZIZ;
    public final CoroutineScope LIZJ;

    public AnonymousClass0940(ExecutorService executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.LIZIZ = completableJobJob$default;
        this.LIZJ = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executor).plus(completableJobJob$default));
    }

    @Override // X.InterfaceC1869610ydw
    public final void LIZ(Function1 block, boolean z) {
        CoroutineStart coroutineStart;
        Intrinsics.checkNotNullParameter(block, "block");
        if (!this.LIZIZ.isActive()) {
            return;
        }
        if (!z) {
            coroutineStart = CoroutineStart.UNDISPATCHED;
        } else {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZJ, null, coroutineStart, new DefaultExecutorsTaskDispatcher$submit$1(block, null), 1, null);
    }
}
