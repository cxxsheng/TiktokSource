package androidx.lifecycle;

import X.C23617097c;
import X.InterfaceC2323308wm;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes45.dex */
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {
    public C23617097c<T> b;

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public final void onActive() {
        super.onActive();
        C23617097c<T> c23617097c = this.b;
        if (c23617097c != null) {
            Job job = c23617097c.LJI;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            c23617097c.LJI = null;
            if (c23617097c.LJFF == null) {
                c23617097c.LJFF = BuildersKt__Builders_commonKt.launch$default(c23617097c.LIZLLL, null, null, new BlockRunner$maybeRun$1(c23617097c, null), 3, null);
            }
        }
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public final void onInactive() {
        super.onInactive();
        C23617097c<T> c23617097c = this.b;
        if (c23617097c != null) {
            if (c23617097c.LJI == null) {
                c23617097c.LJI = BuildersKt__Builders_commonKt.launch$default(c23617097c.LIZLLL, Dispatchers.getMain().getImmediate(), null, new BlockRunner$cancel$1(c23617097c, null), 2, null);
            } else {
                "Cancel call cannot happen without a maybeRun".toString();
                throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Unit LIZ(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.lifecycle.CoroutineLiveData$clearSource$1
            if (r0 == 0) goto L2e
            r3 = r5
            androidx.lifecycle.CoroutineLiveData$clearSource$1 r3 = (androidx.lifecycle.CoroutineLiveData$clearSource$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2e
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            if (r1 == 0) goto L29
            r0 = 1
            if (r1 != r0) goto L34
            java.lang.Object r0 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r2)
        L23:
            r0.getClass()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            r0 = r4
            goto L23
        L2e:
            androidx.lifecycle.CoroutineLiveData$clearSource$1 r3 = new androidx.lifecycle.CoroutineLiveData$clearSource$1
            r3.<init>(r4, r5)
            goto L12
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.CoroutineLiveData.LIZ(kotlin.coroutines.Continuation):kotlin.Unit");
    }

    public CoroutineLiveData(CoroutineContext context, long j, Function2<? super InterfaceC2323308wm<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        this.b = new C23617097c<>(this, block, j, CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(context).plus(SupervisorKt.SupervisorJob((Job) context.get(Job.Key)))), new ALambdaS835S0100000_4((CoroutineLiveData) this, 0));
    }
}
