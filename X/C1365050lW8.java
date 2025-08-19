package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365050lW8 {
    public final int LIZ;
    public final List<C2241861Ci5> LIZIZ;
    public final int LIZJ;
    public final View LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1365050lW8) {
            return CheckNpe.checkEqual(((C1365050lW8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowFilterPopEvent:%s,%s,%s,%s", LIZ());
    }

    public C1365050lW8(int i, int i2, View anchor, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = i2;
        this.LIZLLL = anchor;
    }
}
