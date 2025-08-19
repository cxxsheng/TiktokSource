package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524340Kab {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C524340Kab) {
            return CheckNpe.checkEqual(((C524340Kab) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BeginToDownloadMobParam:%s,%s,%s,%s", LIZ());
    }

    public C524340Kab(String contentType, int i, int i2, String downloadPath) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(downloadPath, "downloadPath");
        this.LIZ = contentType;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = downloadPath;
    }
}
