package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074620dxh {
    public final String LIZ = "#FFFFFF";
    public final String LIZIZ = "#161823";
    public final float LIZJ = 3.0f;
    public final float LIZLLL = 3.0f;
    public final String LJ = "dot";

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1074620dxh) {
            return CheckNpe.checkEqual(((C1074620dxh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Delimiter1:%s,%s,%s,%s,%s", LIZ());
    }
}
