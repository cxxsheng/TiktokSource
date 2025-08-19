package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sa0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727810Sa0 {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C727810Sa0) {
            return CheckNpe.checkEqual(((C727810Sa0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoDetail:%s,%s,%s,%s", LIZ());
    }

    public C727810Sa0(long j, String videoPath, float f, long j2) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.LIZ = videoPath;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = f;
    }
}
