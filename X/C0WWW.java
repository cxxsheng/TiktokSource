package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WWW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WWW {
    public final Activity LIZ;
    public final InterfaceC1152050fya LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WWW) {
            return CheckNpe.checkEqual(((C0WWW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrongPage:%s,%s", LIZ());
    }

    public C0WWW(Activity activity, InterfaceC1152050fya interfaceC1152050fya) {
        this.LIZ = activity;
        this.LIZIZ = interfaceC1152050fya;
    }
}
