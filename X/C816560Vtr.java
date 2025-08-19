package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vtr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816560Vtr {
    public final C816620Vtx LIZ;
    public final C816620Vtx LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C816560Vtr) {
            return CheckNpe.checkEqual(((C816560Vtr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeStampUI:%s,%s", LIZ());
    }

    public C816560Vtr(C816620Vtx bottomTimeStampUI, C816620Vtx postTimeStampUI) {
        Intrinsics.checkNotNullParameter(bottomTimeStampUI, "bottomTimeStampUI");
        Intrinsics.checkNotNullParameter(postTimeStampUI, "postTimeStampUI");
        this.LIZ = bottomTimeStampUI;
        this.LIZIZ = postTimeStampUI;
    }
}
