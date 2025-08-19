package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SD5, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SD5 {
    public final int LIZ = 1920;
    public final int LIZIZ = 1920;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SD5) {
            return CheckNpe.checkEqual(((C0SD5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsImageEditorBuilder$ImageSize:%s,%s", LIZ());
    }
}
