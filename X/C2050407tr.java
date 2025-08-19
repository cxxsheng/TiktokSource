package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2050407tr {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2050407tr) {
            return CheckNpe.checkEqual(((C2050407tr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopFollowParams:%s,%s,%s", LIZ());
    }

    public C2050407tr() {
        this("", false, "");
    }

    public C2050407tr(String uid, boolean z, String enterMethod) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = uid;
        this.LIZIZ = z;
        this.LIZJ = enterMethod;
    }
}
