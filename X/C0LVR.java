package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LVR implements C0LVM {
    public final long LIZ;
    public final RefreshFrom LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LVR) {
            return CheckNpe.checkEqual(((C0LVR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoFrameCache$Refresh:%s,%s,%s", LIZ());
    }

    public C0LVR(long j, RefreshFrom from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = j;
        this.LIZIZ = from;
        this.LIZJ = z;
    }
}
