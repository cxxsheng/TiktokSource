package X;

import X.AbstractC386260EyT;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386170EyK<T, V extends AbstractC386260EyT> implements InterfaceC386460Eyn<T, V> {
    public final InterfaceC386100EyD<V> LIZ;
    public final InterfaceC386270EyU<T, V> LIZIZ;
    public final T LIZJ;
    public final T LIZLLL;
    public final V LJ;
    public final V LJFF;
    public final V LJI;
    public final long LJII;
    public final V LJIIIIZZ;

    public C386170EyK() {
        throw null;
    }

    @Override // X.InterfaceC386460Eyn
    public final /* synthetic */ boolean LIZ(long j) {
        return C386010Ey4.LIZ(this, j);
    }

    @Override // X.InterfaceC386460Eyn
    public final long LIZJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC386460Eyn
    public final InterfaceC386270EyU<T, V> LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC386460Eyn
    public final T LJFF() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC386460Eyn
    public final boolean isInfinite() {
        return this.LIZ.isInfinite();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TargetBasedAnimation: ");
        sb.append(this.LIZJ);
        sb.append(" -> ");
        sb.append(this.LIZLLL);
        sb.append(",initial velocity: ");
        sb.append(this.LJI);
        sb.append(", duration: ");
        sb.append(LIZJ() / 1000000);
        sb.append(" ms,animationSpec: ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC386460Eyn
    public final V LIZIZ(long j) {
        if (!C386010Ey4.LIZ(this, j)) {
            return (V) this.LIZ.LIZLLL(j, this.LJ, this.LJFF, this.LJI);
        }
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC386460Eyn
    public final T LJ(long j) {
        if (!C386010Ey4.LIZ(this, j)) {
            AbstractC386260EyT abstractC386260EyTLJFF = this.LIZ.LJFF(j, this.LJ, this.LJFF, this.LJI);
            int iLIZIZ = abstractC386260EyTLJFF.LIZIZ();
            for (int i = 0; i < iLIZIZ; i++) {
                if (!(!Float.isNaN(abstractC386260EyTLJFF.LIZ(i)))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AnimationVector cannot contain a NaN. ");
                    sb.append(abstractC386260EyTLJFF);
                    sb.append(". Animation: ");
                    sb.append(this);
                    sb.append(", playTimeNanos: ");
                    sb.append(j);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
            return (T) this.LIZIZ.LIZIZ().invoke(abstractC386260EyTLJFF);
        }
        return this.LIZLLL;
    }

    public /* synthetic */ C386170EyK(InterfaceC386000Ey3 interfaceC386000Ey3, InterfaceC386270EyU interfaceC386270EyU, Object obj, Object obj2) {
        this(interfaceC386000Ey3, interfaceC386270EyU, obj, obj2, null);
    }

    public C386170EyK(InterfaceC386000Ey3<T> interfaceC386000Ey3, InterfaceC386270EyU<T, V> interfaceC386270EyU, T t2, T t3, V v) {
        V v2;
        InterfaceC386100EyD<V> interfaceC386100EyDLIZ = interfaceC386000Ey3.LIZ(interfaceC386270EyU);
        this.LIZ = interfaceC386100EyDLIZ;
        this.LIZIZ = interfaceC386270EyU;
        this.LIZJ = t2;
        this.LIZLLL = t3;
        V vInvoke = interfaceC386270EyU.LIZ().invoke(t2);
        this.LJ = vInvoke;
        V vInvoke2 = interfaceC386270EyU.LIZ().invoke(t3);
        this.LJFF = vInvoke2;
        if (v != null) {
            v2 = (V) C386210EyO.LIZ(v);
        } else {
            v2 = (V) interfaceC386270EyU.LIZ().invoke(t2).LIZJ();
            Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        }
        this.LJI = v2;
        this.LJII = interfaceC386100EyDLIZ.LIZ(vInvoke, vInvoke2, v2);
        this.LJIIIIZZ = (V) interfaceC386100EyDLIZ.LJ(vInvoke, vInvoke2, v2);
    }
}
