package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0F63, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F63 extends C0F7C {
    public final InterfaceC387320F0l LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CrossAxisAlignment$HorizontalCrossAxisAlignment:%s", this.LIZIZ);
    }

    public C0F63(InterfaceC387320F0l interfaceC387320F0l) {
        this.LIZIZ = interfaceC387320F0l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F63)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0F63) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }

    @Override // X.C0F7C
    public final int LIZ(int i, LayoutDirection layoutDirection) {
        return this.LIZIZ.LIZ(0, i, layoutDirection);
    }
}
