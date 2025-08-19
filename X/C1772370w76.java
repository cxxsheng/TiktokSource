package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w76, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772370w76 {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final List<IMomentUser> LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1772370w76)) {
            return false;
        }
        C1772370w76 c1772370w76 = (C1772370w76) obj;
        return this.LIZ == c1772370w76.LIZ && Intrinsics.areEqual(this.LIZIZ, c1772370w76.LIZIZ) && this.LIZJ == c1772370w76.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1772370w76.LIZLLL) && Intrinsics.areEqual(this.LJ, c1772370w76.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        List<IMomentUser> list = this.LIZLLL;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentPublishPermissionInternalDialogResult(permission=");
        sb.append(this.LIZ);
        sb.append(", exitMethod=");
        sb.append(this.LIZIZ);
        sb.append(", fromPermission=");
        sb.append(this.LIZJ);
        sb.append(", partSeeUserList=");
        sb.append(this.LIZLLL);
        sb.append(", selectMethod=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1772370w76(String exitMethod, int i, int i2, String selectMethod, List list) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        Intrinsics.checkNotNullParameter(selectMethod, "selectMethod");
        this.LIZ = i;
        this.LIZIZ = exitMethod;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = selectMethod;
    }
}
