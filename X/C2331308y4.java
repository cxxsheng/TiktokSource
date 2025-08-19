package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08y4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2331308y4 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2331308y4) {
            return CheckNpe.checkEqual(((C2331308y4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstantShareApplyParams:%s,%s,%s", LIZ());
    }

    public C2331308y4(String objId, String uid) {
        Intrinsics.checkNotNullParameter(objId, "objId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = 1;
        this.LIZIZ = objId;
        this.LIZJ = uid;
    }
}
