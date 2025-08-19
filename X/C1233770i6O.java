package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i6O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233770i6O {
    public String LIZ;

    public C1233770i6O() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageInfo:%s", this.LIZ);
    }

    public C1233770i6O(int i) {
        this.LIZ = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1233770i6O)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1233770i6O) obj).LIZ}, new Object[]{this.LIZ});
    }
}
