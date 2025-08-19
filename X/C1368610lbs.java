package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368610lbs {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368610lbs) {
            return CheckNpe.checkEqual(((C1368610lbs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleDownloaderKey:%s,%s", LIZ());
    }

    public C1368610lbs(String url, String destFilePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(destFilePath, "destFilePath");
        this.LIZ = url;
        this.LIZIZ = destFilePath;
    }
}
