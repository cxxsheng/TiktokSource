package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0FGT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGT {
    public final String LIZ;
    public final Job LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FGT) {
            return CheckNpe.checkEqual(((C0FGT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScatterManager$TaskInfo:%s,%s", LIZ());
    }

    public C0FGT(String scene, Job job) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(job, "job");
        this.LIZ = scene;
        this.LIZIZ = job;
    }
}
