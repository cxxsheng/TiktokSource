package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20300114Om extends C14PH {
    public final float LIZ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20300114Om) {
            return CheckNpe.checkEqual(((C20300114Om) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    @Override // X.C14PH
    public final String toString() {
        return CheckNpe.toStringFormat("Dimension$Percent:%s", LIZJ());
    }

    public C20300114Om(float f) {
        this.LIZ = f;
    }
}
