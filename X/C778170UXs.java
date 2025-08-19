package X;

import com.bytedance.ies.nlemediajava.utils.concurrent.NLETaskType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778170UXs {
    public final String LIZ;
    public final NLETaskType LIZIZ;
    public final Runnable LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778170UXs) {
            return CheckNpe.checkEqual(((C778170UXs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLETask:%s,%s,%s", LIZ());
    }

    public C778170UXs(String name, NLETaskType type, Runnable runnable) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = name;
        this.LIZIZ = type;
        this.LIZJ = runnable;
    }
}
