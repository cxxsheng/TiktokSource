package X;

import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* renamed from: X.0LU7, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0LU7<DataType, CursorType> {
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public boolean LJII;
    public final List<C1842120xvb> LIZ = new ArrayList();
    public final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);
    public final List<C1842120xvb> LIZJ = new ArrayList();
    public final Mutex LIZLLL = MutexKt.Mutex$default(false, 1, null);
    public boolean LJIIIIZZ = true;

    public abstract void LIZJ();

    public abstract void LIZLLL();

    public final void LIZIZ() {
        if (!this.LJII) {
            this.LJII = true;
            this.LJIIIIZZ = false;
            LIZJ();
        }
    }

    public final void LJ() {
        if (!this.LJIIIIZZ) {
            this.LJIIIIZZ = true;
            this.LJII = false;
            LIZLLL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation r6, kotlin.jvm.functions.Function1 r7) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.picker.data.repository.BasePickerRepository$checkAndRun$1
            if (r0 == 0) goto L5b
            r4 = r6
            com.ss.android.ugc.aweme.im.picker.data.repository.BasePickerRepository$checkAndRun$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.repository.BasePickerRepository$checkAndRun$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L61
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r0 = r3.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r0 = r5.LJII
            if (r0 != 0) goto L3f
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "not initialized"
            r1.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L3f:
            boolean r0 = r5.LJIIIIZZ
            if (r0 == 0) goto L52
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "has been released"
            r1.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L52:
            r4.label = r1
            java.lang.Object r3 = r7.invoke(r4)
            if (r3 != r2) goto L22
            return r2
        L5b:
            com.ss.android.ugc.aweme.im.picker.data.repository.BasePickerRepository$checkAndRun$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.repository.BasePickerRepository$checkAndRun$1
            r4.<init>(r5, r6)
            goto L12
        L61:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LU7.LIZ(kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1):java.lang.Object");
    }
}
