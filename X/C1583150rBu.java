package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583150rBu {
    public final IBaseUser LIZ;
    public boolean LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1583150rBu)) {
            return false;
        }
        C1583150rBu c1583150rBu = (C1583150rBu) obj;
        return Intrinsics.areEqual(this.LIZ, c1583150rBu.LIZ) && this.LIZIZ == c1583150rBu.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1583150rBu.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionUserItem(user=");
        sb.append(this.LIZ);
        sb.append(", isSelected=");
        sb.append(this.LIZIZ);
        sb.append(", tags=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1583150rBu(IBaseUser user, List list) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = false;
        this.LIZJ = list;
    }
}
