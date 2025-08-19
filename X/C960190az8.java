package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0az8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960190az8 {
    public final int LIZ;
    public boolean LIZIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960190az8) {
            return CheckNpe.checkEqual(((C960190az8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedPhotoSubLokiController$ImageShowStatusCheck:%s,%s", LIZ());
    }

    public C960190az8(int i) {
        this.LIZ = i;
    }
}
