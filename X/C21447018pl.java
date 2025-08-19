package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447018pl {
    public double LIZ;
    public double LIZIZ;
    public double LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21447018pl) {
            return CheckNpe.checkEqual(((C21447018pl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompileUploadManager$UploadProgress:%s", LIZ());
    }

    public C21447018pl() {
        this(0.0d);
    }

    public C21447018pl(double d) {
        this.LIZ = d;
    }
}
