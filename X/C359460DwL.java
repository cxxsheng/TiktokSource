package X;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0DwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359460DwL {
    public final int LIZ;
    public final SlcElement LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C359460DwL) {
            return CheckNpe.checkEqual(((C359460DwL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ListElementData:%s,%s", LIZ());
    }

    public C359460DwL(int i, SlcElement slcElement) {
        this.LIZ = i;
        this.LIZIZ = slcElement;
    }
}
