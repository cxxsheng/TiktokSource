package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758090vk4 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758090vk4) {
            return CheckNpe.checkEqual(((C1758090vk4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoGroupNoticeDismissEvent:%s,%s,%s,%s", LIZ());
    }

    public C1758090vk4(boolean z, boolean z2, String sence) {
        Intrinsics.checkNotNullParameter(sence, "sence");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = sence;
        this.LIZLLL = "auto_group_guide_dialog";
    }
}
