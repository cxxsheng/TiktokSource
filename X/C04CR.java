package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04CR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04CR {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04CR) {
            return CheckNpe.checkEqual(((C04CR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiSceneViewManager$ActivityInstance:%s,%s", LIZ());
    }

    public C04CR(String className, int i) {
        Intrinsics.checkNotNullParameter(className, "className");
        this.LIZ = className;
        this.LIZIZ = i;
    }
}
