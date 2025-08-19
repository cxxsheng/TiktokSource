package androidx.compose.foundation.gestures;

import X.InterfaceC371030EZu;
import X.InterfaceC371120Ea3;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes54.dex */
public final class PressGestureScopeImpl implements InterfaceC371030EZu, InterfaceC371120Ea3 {
    public final /* synthetic */ InterfaceC371120Ea3 a;
    public boolean b;
    public boolean c;
    public final Mutex d = MutexKt.Mutex(false);

    @Override // X.InterfaceC371120Ea3
    public final long LJJII(long j) {
        return this.a.LJJII(j);
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return this.a.LJJIIZI(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final int LJJIJIIJIL(float f) {
        return this.a.LJJIJIIJIL(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJIJIL(long j) {
        return this.a.LJJIJIL(j);
    }

    @Override // X.InterfaceC371130Ea4
    public final float LJJJIL(long j) {
        return this.a.LJJJIL(j);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return this.a.LJJLIIIJJIZ(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return this.a.LJLJL(i);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return this.a.LJLJLJ(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.a.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.a.getFontScale();
    }

    public PressGestureScopeImpl(InterfaceC371120Ea3 interfaceC371120Ea3) {
        this.a = interfaceC371120Ea3;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1
            if (r0 == 0) goto L41
            r5 = r7
            androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1 r5 = (androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L41
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L47
            java.lang.Object r1 = r5.L$0
            androidx.compose.foundation.gestures.PressGestureScopeImpl r1 = (androidx.compose.foundation.gestures.PressGestureScopeImpl) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            r0 = 0
            r1.b = r0
            r1.c = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.sync.Mutex r1 = r6.d
            r5.L$0 = r6
            r5.label = r2
            r0 = 0
            java.lang.Object r0 = kotlinx.coroutines.sync.Mutex.DefaultImpls.lock$default(r1, r0, r5, r2, r0)
            if (r0 != r3) goto L3f
            return r3
        L3f:
            r1 = r6
            goto L26
        L41:
            androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1 r5 = new androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1
            r5.<init>(r6, r7)
            goto L12
        L47:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.PressGestureScopeImpl.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    @Override // X.InterfaceC371030EZu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJZLJL(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1
            if (r0 == 0) goto L4f
            r5 = r7
            androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1 r5 = (androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L55
            java.lang.Object r1 = r5.L$0
            androidx.compose.foundation.gestures.PressGestureScopeImpl r1 = (androidx.compose.foundation.gestures.PressGestureScopeImpl) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L27:
            kotlinx.coroutines.sync.Mutex r0 = r1.d
            kotlinx.coroutines.sync.Mutex.DefaultImpls.unlock$default(r0, r3, r2, r3)
        L2c:
            boolean r0 = r1.b
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r0 = r6.b
            if (r0 != 0) goto L4d
            boolean r0 = r6.c
            if (r0 != 0) goto L4d
            kotlinx.coroutines.sync.Mutex r0 = r6.d
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r0 = kotlinx.coroutines.sync.Mutex.DefaultImpls.lock$default(r0, r3, r5, r2, r3)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r1 = r6
            goto L27
        L4d:
            r1 = r6
            goto L2c
        L4f:
            androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1 r5 = new androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1
            r5.<init>(r6, r7)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.PressGestureScopeImpl.LJJIIJZLJL(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
