package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0F64, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F64 extends C0F7C {
    public final InterfaceC387330F0m LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CrossAxisAlignment$VerticalCrossAxisAlignment:%s", this.LIZIZ);
    }

    public C0F64(InterfaceC387330F0m interfaceC387330F0m) {
        this.LIZIZ = interfaceC387330F0m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F64)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0F64) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }

    @Override // X.C0F7C
    public final int LIZ(int i, LayoutDirection layoutDirection) {
        return this.LIZIZ.LIZ(0, i);
    }
}
