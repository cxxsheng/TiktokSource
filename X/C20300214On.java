package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20300214On extends C14PH {
    public final float LIZ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20300214On) {
            return CheckNpe.checkEqual(((C20300214On) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    @Override // X.C14PH
    public final String toString() {
        return CheckNpe.toStringFormat("Dimension$Points:%s", LIZJ());
    }

    public C20300214On(float f) {
        this.LIZ = f;
    }
}
