package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZH implements InterfaceC1390105Pk {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AZH) {
            return CheckNpe.checkEqual(((C0AZH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformPerfFinishMessage:%s,%s", LIZ());
    }

    public C0AZH(String appId, String taskId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ = appId;
        this.LIZIZ = taskId;
    }
}
