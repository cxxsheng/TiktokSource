package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369420ldB {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final CharSequence LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1369420ldB) {
            return CheckNpe.checkEqual(((C1369420ldB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterUIStates$FilterBottomRightBtnState:%s,%s,%s,%s", LIZ());
    }

    public C1369420ldB() {
        this(8, 0, 0, "");
    }

    public C1369420ldB(int i, int i2, int i3, CharSequence btnText) {
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = btnText;
    }
}
