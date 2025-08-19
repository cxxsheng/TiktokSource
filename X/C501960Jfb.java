package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501960Jfb {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C501960Jfb) {
            return CheckNpe.checkEqual(((C501960Jfb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BDXPickPhotosFeature$InputFilePath:%s,%s", LIZ());
    }

    public C501960Jfb(boolean z, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = z;
        this.LIZIZ = path;
    }
}
