package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BPS {
    public final String LIZ;

    public C1BPS() {
        this("long_press_toptab");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IEditPanelAbility$Params:%s", this.LIZ);
    }

    public C1BPS(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterMethod;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BPS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1BPS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
