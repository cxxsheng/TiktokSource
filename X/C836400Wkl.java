package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836400Wkl {
    public final String LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final int LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C836400Wkl) {
            return CheckNpe.checkEqual(((C836400Wkl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PandaViewUtils$DrawableWithTextInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C836400Wkl(String text, int i, int i2, int i3, int i4, float f, float f2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = f2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
