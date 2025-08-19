package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2073007xV {
    public final int LIZ;
    public final View LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2073007xV) {
            return CheckNpe.checkEqual(((C2073007xV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataViewItem:%s,%s", LIZ());
    }

    public C2073007xV(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = i;
        this.LIZIZ = view;
    }
}
