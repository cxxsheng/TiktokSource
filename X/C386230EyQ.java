package X;

import X.AbstractC386260EyT;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386230EyQ<V extends AbstractC386260EyT> implements InterfaceC386240EyR<V> {
    public final InterfaceC386250EyS LIZ;
    public V LIZIZ;
    public V LIZJ;
    public V LIZLLL;
    public final float LJ;

    @Override // X.InterfaceC386240EyR
    public final float LIZ() {
        return this.LJ;
    }

    public C386230EyQ(InterfaceC386250EyS interfaceC386250EyS) {
        this.LIZ = interfaceC386250EyS;
        interfaceC386250EyS.LIZ();
        this.LJ = 0.0f;
    }

    public final long LIZLLL(V v, V v2) {
        if (this.LIZJ == null) {
            V v3 = (V) v.LIZJ();
            Intrinsics.checkNotNull(v3, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
            this.LIZJ = v3;
        }
        V v4 = this.LIZJ;
        if (v4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            v4 = null;
        }
        int iLIZIZ = v4.LIZIZ();
        long jMax = 0;
        for (int i = 0; i < iLIZIZ; i++) {
            InterfaceC386250EyS interfaceC386250EyS = this.LIZ;
            v.LIZ(i);
            jMax = Math.max(jMax, interfaceC386250EyS.LJ(v2.LIZ(i)));
        }
        return jMax;
    }

    public final V LJ(V v, V v2) {
        if (this.LIZLLL == null) {
            V v3 = (V) v.LIZJ();
            Intrinsics.checkNotNull(v3, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
            this.LIZLLL = v3;
        }
        V v4 = this.LIZLLL;
        if (v4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetVector");
            v4 = null;
        }
        int iLIZIZ = v4.LIZIZ();
        for (int i = 0; i < iLIZIZ; i++) {
            V v5 = this.LIZLLL;
            if (v5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("targetVector");
                v5 = null;
            }
            v5.LJ(this.LIZ.LIZIZ(v.LIZ(i), v2.LIZ(i)), i);
        }
        V v6 = this.LIZLLL;
        if (v6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetVector");
            return null;
        }
        return v6;
    }

    @Override // X.InterfaceC386240EyR
    public final V LIZIZ(long j, V v, V v2) {
        if (this.LIZJ == null) {
            V v3 = (V) v.LIZJ();
            Intrinsics.checkNotNull(v3, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
            this.LIZJ = v3;
        }
        V v4 = this.LIZJ;
        if (v4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            v4 = null;
        }
        int iLIZIZ = v4.LIZIZ();
        for (int i = 0; i < iLIZIZ; i++) {
            V v5 = this.LIZJ;
            if (v5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                v5 = null;
            }
            InterfaceC386250EyS interfaceC386250EyS = this.LIZ;
            v.LIZ(i);
            v5.LJ(interfaceC386250EyS.LIZJ(v2.LIZ(i), j), i);
        }
        V v6 = this.LIZJ;
        if (v6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            return null;
        }
        return v6;
    }

    @Override // X.InterfaceC386240EyR
    public final V LIZJ(long j, V v, V v2) {
        if (this.LIZIZ == null) {
            V v3 = (V) v.LIZJ();
            Intrinsics.checkNotNull(v3, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
            this.LIZIZ = v3;
        }
        V v4 = this.LIZIZ;
        if (v4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            v4 = null;
        }
        int iLIZIZ = v4.LIZIZ();
        for (int i = 0; i < iLIZIZ; i++) {
            V v5 = this.LIZIZ;
            if (v5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                v5 = null;
            }
            v5.LJ(this.LIZ.LIZLLL(v.LIZ(i), v2.LIZ(i), j), i);
        }
        V v6 = this.LIZIZ;
        if (v6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            return null;
        }
        return v6;
    }
}
