package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525230Kc2 extends AbstractC525240Kc3 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileDownloader$DownloadStatus$Failed:%s", this.LIZ);
    }

    public C525230Kc2(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C525230Kc2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C525230Kc2) obj).LIZ}, new Object[]{this.LIZ});
    }
}
