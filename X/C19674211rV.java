package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11rV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19674211rV {
    public final InterfaceC19673611rP<?> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetContext:%s", this.LIZ);
    }

    public C19674211rV(InterfaceC19673611rP<?> interfaceC19673611rP) {
        this.LIZ = interfaceC19673611rP;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19674211rV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19674211rV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
