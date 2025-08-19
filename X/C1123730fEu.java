package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1123730fEu {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseImBulletContainerEvent:%s", this.LIZ);
    }

    public C1123730fEu(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.LIZ = containerId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1123730fEu)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1123730fEu) obj).LIZ}, new Object[]{this.LIZ});
    }
}
