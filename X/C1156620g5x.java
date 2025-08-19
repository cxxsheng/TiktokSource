package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0g5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156620g5x {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1156620g5x) {
            return CheckNpe.checkEqual(((C1156620g5x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Params:%s,%s,%s", LIZ());
    }

    public C1156620g5x(Context context, String str, boolean z) {
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
