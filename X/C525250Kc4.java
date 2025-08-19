package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525250Kc4 extends AbstractC525240Kc3 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileDownloader$DownloadStatus$Success:%s", this.LIZ);
    }

    public C525250Kc4(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C525250Kc4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C525250Kc4) obj).LIZ}, new Object[]{this.LIZ});
    }
}
