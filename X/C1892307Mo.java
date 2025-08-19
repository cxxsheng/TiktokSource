package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1892307Mo {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1892307Mo) {
            return CheckNpe.checkEqual(((C1892307Mo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotificationSetting:%s,%s,%s", LIZ());
    }

    public C1892307Mo(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
