package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1366605Gj {
    public final String LIZ;
    public final int LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1366605Gj) {
            return CheckNpe.checkEqual(((C1366605Gj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SetupItem:%s,%s,%s", LIZ());
    }

    public C1366605Gj(int i, String btnName, Function0 clickAction) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.LIZ = btnName;
        this.LIZIZ = i;
        this.LIZJ = clickAction;
    }
}
