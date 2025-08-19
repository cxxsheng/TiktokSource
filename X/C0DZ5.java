package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0DZ5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DZ5 {
    public final float LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0DZ5) {
            return CheckNpe.checkEqual(((C0DZ5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcCSSValue:%s,%s", LIZ());
    }

    public C0DZ5(float f, int i) {
        this.LIZ = f;
        this.LIZIZ = i;
    }
}
