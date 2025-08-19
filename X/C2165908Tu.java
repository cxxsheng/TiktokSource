package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2165908Tu {
    public final List<Integer> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2165908Tu) {
            return CheckNpe.checkEqual(((C2165908Tu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AntiAddictionPushStyle:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2165908Tu(String remindTitle, String buttonTextColor, List buttonConfigs) {
        Intrinsics.checkNotNullParameter(buttonConfigs, "buttonConfigs");
        Intrinsics.checkNotNullParameter(remindTitle, "remindTitle");
        Intrinsics.checkNotNullParameter(buttonTextColor, "buttonTextColor");
        this.LIZ = buttonConfigs;
        this.LIZIZ = remindTitle;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = buttonTextColor;
    }
}
