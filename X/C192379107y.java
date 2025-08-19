package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192379107y {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final User LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192379107y)) {
            return false;
        }
        C192379107y c192379107y = (C192379107y) obj;
        return this.LIZ == c192379107y.LIZ && this.LIZIZ == c192379107y.LIZIZ && Intrinsics.areEqual(this.LIZJ, c192379107y.LIZJ) && this.LIZLLL == c192379107y.LIZLLL && Intrinsics.areEqual(this.LJ, c192379107y.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        User user = this.LJ;
        return iHashCode + (user != null ? user.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditProfileSuccessEvent(type=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", back=");
        sb.append(this.LIZLLL);
        sb.append(", user=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C192379107y(int i, User user, String str, boolean z, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = user;
    }
}
