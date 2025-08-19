package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQT {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompileDoneEvent:%s", this.LIZ);
    }

    public C0UQT(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.LIZ = videoPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UQT)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UQT) obj).LIZ}, new Object[]{this.LIZ});
    }
}
