package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05VU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05VU {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C05VU) {
            return CheckNpe.checkEqual(((C05VU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectFrameVideoDownloadStates:%s,%s", LIZ());
    }

    public C05VU(int i, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = i;
        this.LIZIZ = content;
    }
}
