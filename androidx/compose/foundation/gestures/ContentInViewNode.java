package androidx.compose.foundation.gestures;

import X.C0EX3;
import X.C0EYM;
import X.C0F47;
import X.C0FK7;
import X.C370530EXw;
import X.C373080EdD;
import X.C373090EdE;
import X.C373170EdM;
import X.C386400Eyh;
import X.C387000Ezf;
import X.InterfaceC371170Ea8;
import X.InterfaceC371300EaL;
import X.InterfaceC371960EbP;
import X.InterfaceC372210Ebo;
import X.InterfaceC392390FJy;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;

/* loaded from: classes54.dex */
public final class ContentInViewNode extends C0FK7 implements InterfaceC371960EbP, InterfaceC392390FJy {
    public Orientation n;
    public InterfaceC371170Ea8 o;
    public boolean p;
    public InterfaceC371300EaL q;
    public InterfaceC372210Ebo s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC372210Ebo f5063t;
    public C370530EXw u;
    public boolean v;
    public boolean x;
    public final C373170EdM y;
    public final C373080EdD r = new C373080EdD();
    public long w = 0;

    public final C370530EXw LLFFF() {
        InterfaceC372210Ebo interfaceC372210Ebo;
        InterfaceC372210Ebo interfaceC372210Ebo2 = this.s;
        if (interfaceC372210Ebo2 == null || !interfaceC372210Ebo2.isAttached() || (interfaceC372210Ebo = this.f5063t) == null || !interfaceC372210Ebo.isAttached()) {
            return null;
        }
        return interfaceC372210Ebo2.LJJIIJ(interfaceC372210Ebo, false);
    }

    public final void LLFZ() {
        if (!(!this.x)) {
            "launchAnimation called when previous animation was running".toString();
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        BuildersKt__Builders_commonKt.launch$default(LJLLJ(), null, CoroutineStart.UNDISPATCHED, new ContentInViewNode$launchAnimation$2(this, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[LOOP:0: B:8:0x001a->B:41:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LLFF() {
        /*
            r13 = this;
            long r2 = r13.w
            r0 = 0
            boolean r0 = X.C0F47.LIZ(r2, r0)
            r12 = 0
            if (r0 == 0) goto Lc
            return r12
        Lc:
            X.0EdD r0 = r13.r
            X.0FLp<X.0EdG> r0 = r0.LIZ
            int r7 = r0.c
            r3 = 2
            r2 = 1
            r6 = 0
            if (r7 <= 0) goto L5f
            int r7 = r7 - r2
            T[] r5 = r0.a
        L1a:
            r0 = r5[r7]
            X.0EdG r0 = (X.C373110EdG) r0
            kotlin.jvm.functions.Function0<X.0EXw> r0 = r0.LIZ
            java.lang.Object r4 = r0.invoke()
            X.0EXw r4 = (X.C370530EXw) r4
            if (r4 == 0) goto L59
            float r8 = r4.LIZJ
            float r0 = r4.LIZ
            float r8 = r8 - r0
            float r1 = r4.LIZLLL
            float r0 = r4.LIZIZ
            float r1 = r1 - r0
            long r10 = X.C386410Eyi.LIZ(r8, r1)
            long r0 = r13.w
            long r8 = X.C386400Eyh.LIZIZ(r0)
            androidx.compose.foundation.gestures.Orientation r0 = r13.n
            int[] r1 = X.C373090EdE.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r2) goto L6a
            if (r0 != r3) goto Lb4
            float r1 = X.C387000Ezf.LIZLLL(r10)
            float r0 = X.C387000Ezf.LIZLLL(r8)
            int r0 = java.lang.Float.compare(r1, r0)
        L56:
            if (r0 > 0) goto L77
            r6 = r4
        L59:
            int r7 = r7 + (-1)
            if (r7 >= 0) goto L1a
            if (r6 != 0) goto L7a
        L5f:
            boolean r0 = r13.v
            if (r0 == 0) goto L69
            X.0EXw r6 = r13.LLFFF()
            if (r6 != 0) goto L7a
        L69:
            return r12
        L6a:
            float r1 = X.C387000Ezf.LIZIZ(r10)
            float r0 = X.C387000Ezf.LIZIZ(r8)
            int r0 = java.lang.Float.compare(r1, r0)
            goto L56
        L77:
            if (r6 != 0) goto L7a
            r6 = r4
        L7a:
            long r0 = r13.w
            long r4 = X.C386400Eyh.LIZIZ(r0)
            androidx.compose.foundation.gestures.Orientation r0 = r13.n
            int[] r1 = X.C373090EdE.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r2) goto La4
            if (r0 != r3) goto L9e
            X.0EaL r3 = r13.q
            float r2 = r6.LIZ
            float r1 = r6.LIZJ
            float r1 = r1 - r2
            float r0 = X.C387000Ezf.LIZLLL(r4)
            float r0 = r3.LIZIZ(r2, r1, r0)
            return r0
        L9e:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        La4:
            X.0EaL r3 = r13.q
            float r2 = r6.LIZIZ
            float r1 = r6.LIZLLL
            float r1 = r1 - r2
            float r0 = X.C387000Ezf.LIZIZ(r4)
            float r0 = r3.LIZIZ(r2, r1, r0)
            return r0
        Lb4:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ContentInViewNode.LLFF():float");
    }

    @Override // X.InterfaceC392390FJy
    public final void LJJJLL(NodeCoordinator nodeCoordinator) {
        this.s = nodeCoordinator;
    }

    @Override // X.InterfaceC371960EbP
    public final C370530EXw LJJLL(C370530EXw c370530EXw) {
        if (!C0F47.LIZ(this.w, 0L)) {
            long jLLI = LLI(c370530EXw, this.w);
            return c370530EXw.LIZLLL(C0EX3.LIZ(-C0EYM.LIZLLL(jLLI), -C0EYM.LJ(jLLI)));
        }
        "Expected BringIntoViewRequester to not be used before parents are placed.".toString();
        throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
    }

    @Override // X.InterfaceC392390FJy
    public final void LIZLLL(long j) {
        int iCompare;
        C370530EXw c370530EXwLLFFF;
        long j2 = this.w;
        this.w = j;
        int i = C373090EdE.LIZ[this.n.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iCompare = Intrinsics.compare((int) (j >> 32), (int) (j2 >> 32));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            iCompare = Intrinsics.compare(C0F47.LIZIZ(j), C0F47.LIZIZ(j2));
        }
        if (iCompare < 0 && (c370530EXwLLFFF = LLFFF()) != null) {
            C370530EXw c370530EXw = this.u;
            if (c370530EXw == null) {
                c370530EXw = c370530EXwLLFFF;
            }
            if (!this.x && !this.v && LLFII(c370530EXw, j2) && !LLFII(c370530EXwLLFFF, j)) {
                this.v = true;
                LLFZ();
            }
            this.u = c370530EXwLLFFF;
        }
    }

    public final boolean LLFII(C370530EXw c370530EXw, long j) {
        long jLLI = LLI(c370530EXw, j);
        if (Math.abs(C0EYM.LIZLLL(jLLI)) <= 0.5f && Math.abs(C0EYM.LJ(jLLI)) <= 0.5f) {
            return true;
        }
        return false;
    }

    public final long LLI(C370530EXw c370530EXw, long j) {
        long jLIZIZ = C386400Eyh.LIZIZ(j);
        int i = C373090EdE.LIZ[this.n.ordinal()];
        if (i != 1) {
            if (i == 2) {
                InterfaceC371300EaL interfaceC371300EaL = this.q;
                float f = c370530EXw.LIZ;
                return C0EX3.LIZ(interfaceC371300EaL.LIZIZ(f, c370530EXw.LIZJ - f, C387000Ezf.LIZLLL(jLIZIZ)), 0.0f);
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC371300EaL interfaceC371300EaL2 = this.q;
        float f2 = c370530EXw.LIZIZ;
        return C0EX3.LIZ(0.0f, interfaceC371300EaL2.LIZIZ(f2, c370530EXw.LIZLLL - f2, C387000Ezf.LIZIZ(jLIZIZ)));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    @Override // X.InterfaceC371960EbP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJ(kotlin.jvm.functions.Function0<X.C370530EXw> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            java.lang.Object r2 = r12.invoke()
            X.0EXw r2 = (X.C370530EXw) r2
            r8 = 0
            r9 = 1
            if (r2 == 0) goto Lc9
            long r0 = r11.w
            boolean r0 = r11.LLFII(r2, r0)
            if (r0 != 0) goto Lc9
            kotlinx.coroutines.CancellableContinuationImpl r7 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r13)
            r7.<init>(r0, r9)
            r7.initCancellability()
            X.0EdG r6 = new X.0EdG
            r6.<init>(r12, r7)
            X.0EdD r5 = r11.r
            r5.getClass()
            java.lang.Object r10 = r12.invoke()
            X.0EXw r10 = (X.C370530EXw) r10
            if (r10 != 0) goto L4c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result.m1866constructorimpl(r0)
            r7.resumeWith(r0)
        L38:
            java.lang.Object r1 = r7.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L45
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r13)
        L45:
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lc6
            return r1
        L4c:
            kotlin.jvm.internal.ALambdaS481S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS481S0200000_8
            r0 = 13
            r1.<init>(r5, r6, r0)
            r7.invokeOnCancellation(r1)
            X.0FLp<X.0EdG> r0 = r5.LIZ
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            int r0 = r0.c
            int r0 = r0 - r9
            r1.<init>(r8, r0)
            int r4 = r1.getFirst()
            int r3 = r1.getLast()
            if (r4 > r3) goto Lc0
        L6a:
            X.0FLp<X.0EdG> r0 = r5.LIZ
            T[] r0 = r0.a
            r0 = r0[r3]
            X.0EdG r0 = (X.C373110EdG) r0
            kotlin.jvm.functions.Function0<X.0EXw> r0 = r0.LIZ
            java.lang.Object r2 = r0.invoke()
            X.0EXw r2 = (X.C370530EXw) r2
            if (r2 == 0) goto Lbb
            X.0EXw r1 = r10.LIZIZ(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r10)
            if (r0 == 0) goto L95
            X.0FLp<X.0EdG> r1 = r5.LIZ
            int r0 = r3 + 1
            r1.LIZ(r0, r6)
        L8d:
            boolean r0 = r11.x
            if (r0 != 0) goto L38
            r11.LLFZ()
            goto L38
        L95:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto Lbb
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "bringIntoView call interrupted by a newer, non-overlapping call"
            r2.<init>(r0)
            X.0FLp<X.0EdG> r0 = r5.LIZ
            int r1 = r0.c
            int r1 = r1 - r9
            if (r1 > r3) goto Lbb
        La9:
            X.0FLp<X.0EdG> r0 = r5.LIZ
            T[] r0 = r0.a
            r0 = r0[r3]
            X.0EdG r0 = (X.C373110EdG) r0
            kotlinx.coroutines.CancellableContinuation<kotlin.Unit> r0 = r0.LIZIZ
            r0.cancel(r2)
            if (r1 == r3) goto Lbb
            int r1 = r1 + 1
            goto La9
        Lbb:
            if (r3 == r4) goto Lc0
            int r3 = r3 + (-1)
            goto L6a
        Lc0:
            X.0FLp<X.0EdG> r0 = r5.LIZ
            r0.LIZ(r8, r6)
            goto L8d
        Lc6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ContentInViewNode.LJJJ(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public ContentInViewNode(Orientation orientation, InterfaceC371170Ea8 interfaceC371170Ea8, boolean z, InterfaceC371300EaL interfaceC371300EaL) {
        this.n = orientation;
        this.o = interfaceC371170Ea8;
        this.p = z;
        this.q = interfaceC371300EaL;
        this.y = new C373170EdM(this.q.LIZ());
    }
}
