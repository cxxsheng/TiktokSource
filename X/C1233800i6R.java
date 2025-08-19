package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;

/* renamed from: X.0i6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233800i6R {
    public final File LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1233800i6R) {
            return CheckNpe.checkEqual(((C1233800i6R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConfigFile:%s,%s", LIZ());
    }

    public C1233800i6R(File file, long j) {
        this.LIZ = file;
        this.LIZIZ = j;
    }
}
