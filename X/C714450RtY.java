package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714450RtY {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final HashMap<String, Object> LIZLLL;

    public C714450RtY() {
        this(null, null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C714450RtY) {
            return CheckNpe.checkEqual(((C714450RtY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcUploadMaskResult:%s,%s,%s,%s", LIZ());
    }

    public C714450RtY(String sourcePath, String tosUri, int i) {
        HashMap<String, Object> perfParams;
        sourcePath = (i & 1) != 0 ? "" : sourcePath;
        tosUri = (i & 2) != 0 ? "" : tosUri;
        if ((i & 8) != 0) {
            perfParams = new HashMap<>();
        } else {
            perfParams = null;
        }
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(tosUri, "tosUri");
        Intrinsics.checkNotNullParameter(perfParams, "perfParams");
        this.LIZ = sourcePath;
        this.LIZIZ = tosUri;
        this.LIZJ = false;
        this.LIZLLL = perfParams;
    }
}
