package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FXP, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FXP implements InterfaceC2312511FXa {
    public final View LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1FXP) {
            return CheckNpe.checkEqual(((C1FXP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DropDownParams:%s,%s,%s,%s", LIZ());
    }

    public C1FXP(int i, int i2, int i3, View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LIZ = anchor;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
