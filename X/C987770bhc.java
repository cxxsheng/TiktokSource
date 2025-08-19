package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987770bhc {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C987770bhc) {
            return CheckNpe.checkEqual(((C987770bhc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompleteParamWrapper:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C987770bhc(int i, int i2, int i3, int i4, String id, String anchorViewName, String iconName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(anchorViewName, "anchorViewName");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        this.LIZ = i;
        this.LIZIZ = id;
        this.LIZJ = anchorViewName;
        this.LIZLLL = iconName;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
