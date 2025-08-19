package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T77, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T77 {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T77) {
            return CheckNpe.checkEqual(((C0T77) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniWindowsPreviewApi$SeekTimeData:%s,%s", LIZ());
    }

    public C0T77(long j, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = j;
        this.LIZIZ = scene;
    }
}
