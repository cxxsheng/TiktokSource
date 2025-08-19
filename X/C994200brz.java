package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994200brz {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C994200brz) {
            return CheckNpe.checkEqual(((C994200brz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullFeedStyleSwitchDidMountEvent:%s,%s,%s", LIZ());
    }

    public C994200brz(int i, int i2, String viewName) {
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = viewName;
    }
}
