package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BGL {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0BGL) {
            return CheckNpe.checkEqual(((C0BGL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogClickMap$DialogItem:%s,%s", LIZ());
    }

    public C0BGL(int i, String actionInfo) {
        Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
        this.LIZ = i;
        this.LIZIZ = actionInfo;
    }
}
