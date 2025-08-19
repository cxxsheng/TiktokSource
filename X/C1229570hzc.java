package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229570hzc implements InterfaceC534800KrT {
    public final boolean LIZ;
    public final View LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1229570hzc) {
            return CheckNpe.checkEqual(((C1229570hzc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SightMaskViewEvent:%s,%s", LIZ());
    }

    public C1229570hzc(boolean z, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = z;
        this.LIZIZ = view;
    }
}
