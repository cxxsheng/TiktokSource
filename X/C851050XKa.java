package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851050XKa {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C851050XKa() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C851050XKa) {
            return CheckNpe.checkEqual(((C851050XKa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingGroupDetailData:%s,%s,%s", LIZ());
    }

    public C851050XKa(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
