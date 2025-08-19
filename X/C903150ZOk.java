package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903150ZOk {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C903150ZOk) {
            return CheckNpe.checkEqual(((C903150ZOk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DisplayRatio:%s,%s", LIZ());
    }

    public C903150ZOk(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
