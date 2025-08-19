package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206170hNs {
    public final C1206180hNt LIZ;
    public final Size LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1206170hNs) {
            return CheckNpe.checkEqual(((C1206170hNs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiImageHelper$ImageContainerSizeState:%s,%s", LIZ());
    }

    public C1206170hNs(C1206180hNt imageSizeState, Size containerSizeDp) {
        Intrinsics.checkNotNullParameter(imageSizeState, "imageSizeState");
        Intrinsics.checkNotNullParameter(containerSizeDp, "containerSizeDp");
        this.LIZ = imageSizeState;
        this.LIZIZ = containerSizeDp;
    }
}
