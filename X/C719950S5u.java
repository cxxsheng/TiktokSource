package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719950S5u {
    public String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C719950S5u) {
            return CheckNpe.checkEqual(((C719950S5u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageGroupFrameItem:%s,%s,%s,%s", LIZ());
    }

    public C719950S5u(String uri, int i, String originPath, String extractPath) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(extractPath, "extractPath");
        this.LIZ = uri;
        this.LIZIZ = i;
        this.LIZJ = originPath;
        this.LIZLLL = extractPath;
    }
}
