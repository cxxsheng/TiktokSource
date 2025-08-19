package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652140PbF {
    public boolean LIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C652140PbF) {
            return CheckNpe.checkEqual(((C652140PbF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LyricDownloader$LyricDownloadState:%s", LIZ());
    }
}
