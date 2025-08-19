package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2072507xQ {
    public final int LIZ;
    public final View LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2072507xQ) {
            return CheckNpe.checkEqual(((C2072507xQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevShortTermIcon:%s,%s,%s,%s", LIZ());
    }

    public C2072507xQ(int i, long j, View view, String iconDesc) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(iconDesc, "iconDesc");
        this.LIZ = i;
        this.LIZIZ = view;
        this.LIZJ = j;
        this.LIZLLL = iconDesc;
    }
}
