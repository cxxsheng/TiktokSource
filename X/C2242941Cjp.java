package X;

import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Cjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242941Cjp {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C2242941Cjp() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2242941Cjp) {
            return CheckNpe.checkEqual(((C2242941Cjp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeExpandClickAreaUtil$InteractiveNoticeExpandCoverClickArea:%s,%s,%s,%s", LIZ());
    }

    public C2242941Cjp(int i) {
        int iDp2px = UnitUtils.dp2px(30.0d);
        int iDp2px2 = UnitUtils.dp2px(100.0d);
        int iDp2px3 = UnitUtils.dp2px(0.0d);
        int iDp2px4 = UnitUtils.dp2px(30.0d);
        this.LIZ = iDp2px;
        this.LIZIZ = iDp2px2;
        this.LIZJ = iDp2px3;
        this.LIZLLL = iDp2px4;
    }
}
