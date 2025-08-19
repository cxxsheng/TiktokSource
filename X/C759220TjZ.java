package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759220TjZ {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final C759110TjO LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C759220TjZ)) {
            return false;
        }
        C759220TjZ c759220TjZ = (C759220TjZ) obj;
        return this.LIZ == c759220TjZ.LIZ && this.LIZIZ == c759220TjZ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c759220TjZ.LIZJ) && this.LIZLLL == c759220TjZ.LIZLLL && this.LJ == c759220TjZ.LJ;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C759110TjO c759110TjO = this.LIZJ;
        return ((((i + (c759110TjO == null ? 0 : c759110TjO.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleEditorExtraStates(isExpandButtonShow=");
        sb.append(this.LIZ);
        sb.append(", isHashTagBtnShow=");
        sb.append(this.LIZIZ);
        sb.append(", expandButtonStyle=");
        sb.append(this.LIZJ);
        sb.append(", isShow=");
        sb.append(this.LIZLLL);
        sb.append(", isLogin=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C759220TjZ(boolean z, boolean z2, C759110TjO c759110TjO, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c759110TjO;
        this.LIZLLL = z3;
        this.LJ = z4;
    }

    public static C759220TjZ LIZ(C759220TjZ c759220TjZ, boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        C759110TjO c759110TjO;
        boolean z5 = z3;
        boolean z6 = z2;
        boolean z7 = z;
        if ((i & 1) != 0) {
            z7 = c759220TjZ.LIZ;
        }
        if ((i & 2) != 0) {
            z4 = c759220TjZ.LIZIZ;
        } else {
            z4 = false;
        }
        if ((i & 4) != 0) {
            c759110TjO = c759220TjZ.LIZJ;
        } else {
            c759110TjO = null;
        }
        if ((i & 8) != 0) {
            z6 = c759220TjZ.LIZLLL;
        }
        if ((i & 16) != 0) {
            z5 = c759220TjZ.LJ;
        }
        c759220TjZ.getClass();
        return new C759220TjZ(z7, z4, c759110TjO, z6, z5);
    }
}
