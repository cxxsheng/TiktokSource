package X;

import android.graphics.Typeface;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19277810Nh {
    public final Typeface LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19277810Nh) {
            return CheckNpe.checkEqual(((C19277810Nh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Data:%s,%s,%s,%s,%s", LIZ());
    }

    public C19277810Nh(Typeface typeFace, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(typeFace, "typeFace");
        this.LIZ = typeFace;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
