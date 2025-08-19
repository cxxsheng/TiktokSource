package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Kc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525210Kc0 extends AbstractC525240Kc3 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C525210Kc0) {
            return CheckNpe.checkEqual(((C525210Kc0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileDownloader$DownloadStatus$Paused:%s", LIZ());
    }

    public C525210Kc0(int i) {
        this.LIZ = i;
    }
}
