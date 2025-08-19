package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eJZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088180eJZ {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1088180eJZ() {
        int i = 0;
        this(i, i, i, i, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1088180eJZ) {
            return CheckNpe.checkEqual(((C1088180eJZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareIconParams:%s,%s,%s,%s", LIZ());
    }

    public C1088180eJZ(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }

    public /* synthetic */ C1088180eJZ(int i, int i2, int i3, int i4, int i5) {
        this((i5 & 1) != 0 ? C689430QuI.LIZ(32) : i, (i5 & 2) != 0 ? C689430QuI.LIZ(32) : i2, (i5 & 4) != 0 ? R.drawable.__res_0x7f085917 : i3, (i5 & 8) != 0 ? R.drawable.__res_0x7f085913 : i4);
    }
}
