package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624250sGC {
    public final C961280b0t LIZ;
    public final C1624260sGD LIZIZ;
    public final boolean LIZJ;

    public C1624250sGC() {
        this(null, false, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1624250sGC) {
            return CheckNpe.checkEqual(((C1624250sGC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevCardConfig:%s,%s,%s", LIZ());
    }

    public C1624250sGC(C1624260sGD margin, boolean z, int i) {
        C961280b0t size;
        if ((i & 1) != 0) {
            size = new C961280b0t(0);
        } else {
            size = null;
        }
        margin = (i & 2) != 0 ? new C1624260sGD(0, 0, 0, 0) : margin;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(margin, "margin");
        this.LIZ = size;
        this.LIZIZ = margin;
        this.LIZJ = z;
    }
}
