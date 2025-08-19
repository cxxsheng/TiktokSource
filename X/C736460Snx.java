package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736460Snx {
    public static final C736460Snx LJIIIIZZ = new C736460Snx(0, 0, 0, 0, 0, "default", "empty", 0);
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C736460Snx) {
            return CheckNpe.checkEqual(((C736460Snx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowSizeRect:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C736460Snx(int i, int i2, int i3, int i4, int i5, String from, String style, int i6) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = from;
        this.LIZIZ = style;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = i6;
    }
}
