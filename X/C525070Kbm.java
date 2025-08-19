package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Kbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525070Kbm extends AbstractC525080Kbn {
    public final double LIZ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C525070Kbm) {
            return CheckNpe.checkEqual(((C525070Kbm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileMessageSender$Uploader$Status$Uploading:%s", LIZ());
    }

    public C525070Kbm(double d) {
        this.LIZ = d;
    }
}
