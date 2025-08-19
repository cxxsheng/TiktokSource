package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268901Dkb {
    public final InterfaceC2268921Dkd<Scene> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2268901Dkb() {
        boolean z = false;
        this(z, z, z, z, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2268901Dkb)) {
            return false;
        }
        C2268901Dkb c2268901Dkb = (C2268901Dkb) obj;
        return Intrinsics.areEqual(this.LIZ, c2268901Dkb.LIZ) && this.LIZIZ == c2268901Dkb.LIZIZ && this.LIZJ == c2268901Dkb.LIZJ && this.LIZLLL == c2268901Dkb.LIZLLL && this.LJ == c2268901Dkb.LJ;
    }

    public final int hashCode() {
        InterfaceC2268921Dkd<Scene> interfaceC2268921Dkd = this.LIZ;
        return ((((((((interfaceC2268921Dkd == null ? 0 : interfaceC2268921Dkd.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushParams(predicate=");
        sb.append(this.LIZ);
        sb.append(", usePostInLifecycle=");
        sb.append(this.LIZIZ);
        sb.append(", forDisableTranslucent=");
        sb.append(this.LIZJ);
        sb.append(", forDisableAnim=");
        sb.append(this.LIZLLL);
        sb.append(", hideView=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C2268901Dkb LIZ(C2268901Dkb c2268901Dkb, C2268871DkY c2268871DkY) {
        return new C2268901Dkb(c2268871DkY, c2268901Dkb.LIZIZ, c2268901Dkb.LIZJ, c2268901Dkb.LIZLLL, c2268901Dkb.LJ);
    }

    public C2268901Dkb(InterfaceC2268921Dkd<Scene> interfaceC2268921Dkd, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = interfaceC2268921Dkd;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
    }

    public /* synthetic */ C2268901Dkb(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this((InterfaceC2268921Dkd<Scene>) null, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4);
    }
}
