package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978600bSp {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C978600bSp) {
            return CheckNpe.checkEqual(((C978600bSp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C978600bSp(String anchorViewName, String iconName, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(anchorViewName, "anchorViewName");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        this.LIZ = anchorViewName;
        this.LIZIZ = iconName;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
