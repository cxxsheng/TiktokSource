package X;

import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.102d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192228102d {
    public final boolean LIZ;
    public final int LIZIZ;

    public C192228102d() {
        this(3);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192228102d) {
            return CheckNpe.checkEqual(((C192228102d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertContactConfig:%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C192228102d(int i) {
        boolean z;
        int i2 = 0;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            RelationService.INSTANCE.abService().LIZJ();
            i2 = 3;
        }
        this(z, i2);
    }

    public C192228102d(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
