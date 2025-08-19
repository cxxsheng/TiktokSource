package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237941Cbl {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final float LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237941Cbl) {
            return CheckNpe.checkEqual(((C2237941Cbl) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniVoiceCloneUIState:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C2237941Cbl(boolean z, String readSampleText, float f, boolean z2, boolean z3, int i) {
        Intrinsics.checkNotNullParameter(readSampleText, "readSampleText");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = readSampleText;
        this.LJ = i;
        this.LJFF = f;
    }

    public static C2237941Cbl LIZ(C2237941Cbl c2237941Cbl, boolean z, boolean z2, boolean z3, String str, int i, float f, int i2) {
        float f2 = f;
        int i3 = i;
        String readSampleText = str;
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i2 & 1) != 0) {
            z6 = c2237941Cbl.LIZ;
        }
        if ((i2 & 2) != 0) {
            z5 = c2237941Cbl.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z4 = c2237941Cbl.LIZJ;
        }
        if ((i2 & 8) != 0) {
            readSampleText = c2237941Cbl.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            i3 = c2237941Cbl.LJ;
        }
        if ((i2 & 32) != 0) {
            f2 = c2237941Cbl.LJFF;
        }
        c2237941Cbl.getClass();
        Intrinsics.checkNotNullParameter(readSampleText, "readSampleText");
        return new C2237941Cbl(z6, readSampleText, f2, z5, z4, i3);
    }
}
