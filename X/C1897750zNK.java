package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zNK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897750zNK {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1897750zNK) {
            return CheckNpe.checkEqual(((C1897750zNK) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterGenerateActionComponentStates:%s,%s", LIZIZ());
    }

    public C1897750zNK(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }

    public static C1897750zNK LIZ(C1897750zNK c1897750zNK, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c1897750zNK.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1897750zNK.LIZIZ;
        }
        c1897750zNK.getClass();
        return new C1897750zNK(z, z2);
    }
}
