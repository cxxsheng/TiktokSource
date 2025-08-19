package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1415305Zc {
    public final int LIZ;
    public final int LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1415305Zc) {
            return CheckNpe.checkEqual(((C1415305Zc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectViewStyleConfig:%s,%s,%s", LIZ());
    }

    public C1415305Zc(int i, int i2, Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = clickAction;
    }
}
