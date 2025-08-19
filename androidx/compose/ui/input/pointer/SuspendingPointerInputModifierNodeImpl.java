package androidx.compose.ui.input.pointer;

import X.C0EYM;
import X.C0F05;
import X.C0F47;
import X.C0FK2;
import X.C0FK7;
import X.C371320EaN;
import X.C371890EbI;
import X.C373230EdS;
import X.C373240EdT;
import X.C373510Edu;
import X.C386410Eyi;
import X.C386950Eza;
import X.C387000Ezf;
import X.C392820FLp;
import X.InterfaceC371120Ea3;
import X.InterfaceC371230EaE;
import X.InterfaceC371240EaF;
import X.InterfaceC371430EaY;
import X.InterfaceC371480Ead;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class SuspendingPointerInputModifierNodeImpl extends C0FK7 implements InterfaceC371480Ead, InterfaceC371230EaE, InterfaceC371120Ea3 {
    public Function2<? super InterfaceC371230EaE, ? super Continuation<? super Unit>, ? extends Object> n;
    public Job o;
    public C373510Edu s;
    public C373510Edu p = C373230EdS.LIZ;
    public final C392820FLp<PointerEventHandlerCoroutine<?>> q = new C392820FLp<>(new PointerEventHandlerCoroutine[16]);
    public final C392820FLp<PointerEventHandlerCoroutine<?>> r = new C392820FLp<>(new PointerEventHandlerCoroutine[16]);

    /* renamed from: t, reason: collision with root package name */
    public long f5069t = 0;

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ long LJJII(long j) {
        return C386950Eza.LIZJ(this, j);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ int LJJIJIIJIL(float f) {
        return C386950Eza.LIZ(f, this);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ float LJJIJIL(long j) {
        return C386950Eza.LIZIZ(this, j);
    }

    @Override // X.InterfaceC371130Ea4
    public final /* synthetic */ float LJJJIL(long j) {
        return C0F05.LIZ(this, j);
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJJJJZ() {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJLI() {
        return false;
    }

    public final /* synthetic */ long LLFFF(float f) {
        return C0F05.LIZIZ(this, f);
    }

    public final class PointerEventHandlerCoroutine<R> implements InterfaceC371240EaF, InterfaceC371120Ea3, Continuation<R> {
        public final Continuation<R> a;
        public final /* synthetic */ SuspendingPointerInputModifierNodeImpl b;
        public CancellableContinuationImpl c;
        public PointerEventPass d = PointerEventPass.Main;
        public final EmptyCoroutineContext e = EmptyCoroutineContext.INSTANCE;

        @Override // X.InterfaceC371120Ea3
        public final long LJJII(long j) {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.b;
            suspendingPointerInputModifierNodeImpl.getClass();
            return C386950Eza.LIZJ(suspendingPointerInputModifierNodeImpl, j);
        }

        @Override // X.InterfaceC371120Ea3
        public final long LJJIIZI(float f) {
            return this.b.LJJIIZI(f);
        }

        @Override // X.InterfaceC371120Ea3
        public final int LJJIJIIJIL(float f) {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.b;
            suspendingPointerInputModifierNodeImpl.getClass();
            return C386950Eza.LIZ(f, suspendingPointerInputModifierNodeImpl);
        }

        @Override // X.InterfaceC371120Ea3
        public final float LJJIJIL(long j) {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.b;
            suspendingPointerInputModifierNodeImpl.getClass();
            return C386950Eza.LIZIZ(suspendingPointerInputModifierNodeImpl, j);
        }

        @Override // X.InterfaceC371130Ea4
        public final float LJJJIL(long j) {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.b;
            suspendingPointerInputModifierNodeImpl.getClass();
            return C0F05.LIZ(suspendingPointerInputModifierNodeImpl, j);
        }

        @Override // X.InterfaceC371120Ea3
        public final float LJLJL(int i) {
            return this.b.LJLJL(i);
        }

        @Override // X.InterfaceC371120Ea3
        public final float LJLJLJ(float f) {
            return this.b.LJLJLJ(f);
        }

        @Override // X.InterfaceC371120Ea3
        public final float getDensity() {
            return this.b.getDensity();
        }

        @Override // X.InterfaceC371130Ea4
        public final float getFontScale() {
            return this.b.getFontScale();
        }

        @Override // kotlin.coroutines.Continuation
        public final CoroutineContext getContext() {
            return this.e;
        }

        @Override // X.InterfaceC371240EaF
        public final long LIZ() {
            return SuspendingPointerInputModifierNodeImpl.this.f5069t;
        }

        @Override // X.InterfaceC371240EaF
        public final C373510Edu LJJLIIIJILLIZJL() {
            return SuspendingPointerInputModifierNodeImpl.this.p;
        }

        @Override // X.InterfaceC371240EaF
        public final InterfaceC371430EaY getViewConfiguration() {
            return SuspendingPointerInputModifierNodeImpl.this.getViewConfiguration();
        }

        @Override // X.InterfaceC371240EaF
        public final long LJJZZI() {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = SuspendingPointerInputModifierNodeImpl.this;
            long jLIZJ = C386950Eza.LIZJ(suspendingPointerInputModifierNodeImpl, suspendingPointerInputModifierNodeImpl.getViewConfiguration().LIZLLL());
            long j = suspendingPointerInputModifierNodeImpl.f5069t;
            return C386410Eyi.LIZ(Math.max(0.0f, C387000Ezf.LIZLLL(jLIZJ) - ((int) (j >> 32))) / 2.0f, Math.max(0.0f, C387000Ezf.LIZIZ(jLIZJ) - C0F47.LIZIZ(j)) / 2.0f);
        }

        @Override // X.InterfaceC371120Ea3
        public final float LJJLIIIJJIZ(float f) {
            return f * this.b.getDensity();
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = SuspendingPointerInputModifierNodeImpl.this;
            synchronized (suspendingPointerInputModifierNodeImpl.q) {
                suspendingPointerInputModifierNodeImpl.q.LJIIJJI(this);
            }
            this.a.resumeWith(obj);
        }

        public PointerEventHandlerCoroutine(CancellableContinuationImpl cancellableContinuationImpl) {
            this.a = cancellableContinuationImpl;
            this.b = SuspendingPointerInputModifierNodeImpl.this;
        }

        @Override // X.InterfaceC371240EaF
        public final Object LJJJJ(PointerEventPass pointerEventPass, BaseContinuationImpl baseContinuationImpl) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(baseContinuationImpl), 1);
            cancellableContinuationImpl.initCancellability();
            this.d = pointerEventPass;
            this.c = cancellableContinuationImpl;
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(baseContinuationImpl);
            }
            return result;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
        @Override // X.InterfaceC371240EaF
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final <T> java.lang.Object LJJLIIJ(long r12, kotlin.jvm.functions.Function2<? super X.InterfaceC371240EaF, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r14, kotlin.coroutines.Continuation<? super T> r15) {
            /*
                r11 = this;
                boolean r0 = r15 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1
                if (r0 == 0) goto L24
                r3 = r15
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 r3 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) r3
                int r2 = r3.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L24
                int r2 = r2 - r1
                r3.label = r2
            L12:
                java.lang.Object r1 = r3.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r3.label
                r2 = 1
                if (r0 == 0) goto L36
                if (r0 != r2) goto L2e
                java.lang.Object r5 = r3.L$0
                kotlinx.coroutines.Job r5 = (kotlinx.coroutines.Job) r5
                goto L2a
            L24:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 r3 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1
                r3.<init>(r11, r15)
                goto L12
            L2a:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L76
                goto L70
            L2e:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L36:
                kotlin.ResultKt.throwOnFailure(r1)
                r5 = 0
                int r0 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
                if (r0 > 0) goto L52
                kotlinx.coroutines.CancellableContinuationImpl r1 = r11.c
                if (r1 == 0) goto L52
                androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r0 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                r0.<init>(r12)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                kotlin.Result.m1866constructorimpl(r0)
                r1.resumeWith(r0)
            L52:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.this
                kotlinx.coroutines.CoroutineScope r5 = r0.LJLLJ()
                r6 = 0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1 r8 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1
                r8.<init>(r12, r11, r6)
                r9 = 3
                r7 = r6
                r10 = r6
                kotlinx.coroutines.Job r5 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
                r3.L$0 = r5     // Catch: java.lang.Throwable -> L76
                r3.label = r2     // Catch: java.lang.Throwable -> L76
                java.lang.Object r1 = r14.invoke(r11, r3)     // Catch: java.lang.Throwable -> L76
                if (r1 != r4) goto L70
                return r4
            L70:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r0 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.INSTANCE
                r5.cancel(r0)
                return r1
            L76:
                r1 = move-exception
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r0 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.INSTANCE
                r5.cancel(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.LJJLIIJ(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // X.InterfaceC371230EaE
    public final long LIZ() {
        return this.f5069t;
    }

    @Override // X.InterfaceC373440Edn
    public final void LJIJI() {
        LJJIJL();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJIZ() {
        LJJIJL();
    }

    @Override // X.C0FK7
    public final void LJZ() {
        LJJIJL();
    }

    @Override // X.InterfaceC371230EaE
    public final InterfaceC371430EaY getViewConfiguration() {
        return C0FK2.LJ(this).s;
    }

    @Override // X.InterfaceC371480Ead
    public final void LJJIJL() {
        Job job = this.o;
        if (job != null) {
            job.cancel((CancellationException) new PointerInputResetException());
            this.o = null;
        }
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return C0FK2.LJ(this).q.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return C0FK2.LJ(this).q.getFontScale();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJJJI() {
        C373510Edu c373510Edu = this.s;
        if (c373510Edu == null) {
            return;
        }
        List<C373240EdT> list = c373510Edu.LIZ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!(true ^ list.get(i).LIZLLL)) {
                List<C373240EdT> list2 = c373510Edu.LIZ;
                ArrayList arrayList = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C373240EdT c373240EdT = list2.get(i2);
                    long j = c373240EdT.LIZ;
                    long j2 = c373240EdT.LIZJ;
                    long j3 = c373240EdT.LIZIZ;
                    float f = c373240EdT.LJ;
                    boolean z = c373240EdT.LIZLLL;
                    arrayList.add(new C373240EdT(j, j3, j2, false, f, j3, j2, z, z, 1, C0EYM.LIZIZ));
                }
                C373510Edu c373510Edu2 = new C373510Edu(arrayList, null);
                this.p = c373510Edu2;
                LLFF(c373510Edu2, PointerEventPass.Initial);
                LLFF(c373510Edu2, PointerEventPass.Main);
                LLFF(c373510Edu2, PointerEventPass.Final);
                this.s = null;
                return;
            }
        }
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return i / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return f / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LLFFF(LJLJLJ(f));
    }

    public SuspendingPointerInputModifierNodeImpl(Function2<? super InterfaceC371230EaE, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.n = function2;
    }

    @Override // X.InterfaceC371230EaE
    public final <R> Object LJJL(Function2<? super InterfaceC371240EaF, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        PointerEventHandlerCoroutine pointerEventHandlerCoroutine = new PointerEventHandlerCoroutine(cancellableContinuationImpl);
        synchronized (this.q) {
            this.q.LIZIZ(pointerEventHandlerCoroutine);
            Continuation<Unit> continuationCreateCoroutine = ContinuationKt.createCoroutine(function2, pointerEventHandlerCoroutine, pointerEventHandlerCoroutine);
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuationCreateCoroutine.resumeWith(unit);
        }
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS892S0100000_8(pointerEventHandlerCoroutine, 66));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void LLFF(C373510Edu c373510Edu, PointerEventPass pointerEventPass) {
        CancellableContinuationImpl cancellableContinuationImpl;
        C392820FLp<PointerEventHandlerCoroutine<?>> c392820FLp;
        int i;
        CancellableContinuationImpl cancellableContinuationImpl2;
        synchronized (this.q) {
            C392820FLp<PointerEventHandlerCoroutine<?>> c392820FLp2 = this.r;
            c392820FLp2.LIZJ(c392820FLp2.c, this.q);
        }
        try {
            int i2 = C371890EbI.LIZ[pointerEventPass.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3 && (i = (c392820FLp = this.r).c) > 0) {
                    int i3 = i - 1;
                    PointerEventHandlerCoroutine<?>[] pointerEventHandlerCoroutineArr = c392820FLp.a;
                    do {
                        PointerEventHandlerCoroutine<?> pointerEventHandlerCoroutine = pointerEventHandlerCoroutineArr[i3];
                        if (pointerEventPass == pointerEventHandlerCoroutine.d && (cancellableContinuationImpl2 = pointerEventHandlerCoroutine.c) != null) {
                            pointerEventHandlerCoroutine.c = null;
                            Result.m1866constructorimpl(c373510Edu);
                            cancellableContinuationImpl2.resumeWith(c373510Edu);
                        }
                        i3--;
                    } while (i3 >= 0);
                }
            } else {
                C392820FLp<PointerEventHandlerCoroutine<?>> c392820FLp3 = this.r;
                int i4 = c392820FLp3.c;
                if (i4 > 0) {
                    PointerEventHandlerCoroutine<?>[] pointerEventHandlerCoroutineArr2 = c392820FLp3.a;
                    int i5 = 0;
                    do {
                        PointerEventHandlerCoroutine<?> pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutineArr2[i5];
                        if (pointerEventPass == pointerEventHandlerCoroutine2.d && (cancellableContinuationImpl = pointerEventHandlerCoroutine2.c) != null) {
                            pointerEventHandlerCoroutine2.c = null;
                            Result.m1866constructorimpl(c373510Edu);
                            cancellableContinuationImpl.resumeWith(c373510Edu);
                        }
                        i5++;
                    } while (i5 < i4);
                }
            }
        } finally {
            this.r.LJFF();
        }
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJLI(C373510Edu c373510Edu, PointerEventPass pointerEventPass, long j) {
        this.f5069t = j;
        if (pointerEventPass == PointerEventPass.Initial) {
            this.p = c373510Edu;
        }
        if (this.o == null) {
            this.o = BuildersKt__Builders_commonKt.launch$default(LJLLJ(), null, CoroutineStart.UNDISPATCHED, new SuspendingPointerInputModifierNodeImpl$onPointerEvent$1(this, null), 1, null);
        }
        LLFF(c373510Edu, pointerEventPass);
        List<C373240EdT> list = c373510Edu.LIZ;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (!C371320EaN.LIZJ(list.get(i))) {
                    break;
                } else {
                    i++;
                }
            } else {
                c373510Edu = null;
                break;
            }
        }
        this.s = c373510Edu;
    }
}
