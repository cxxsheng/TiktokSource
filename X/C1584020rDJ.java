package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584020rDJ {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final IBaseUser LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1584020rDJ)) {
            return false;
        }
        C1584020rDJ c1584020rDJ = (C1584020rDJ) obj;
        return this.LIZ == c1584020rDJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1584020rDJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1584020rDJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1584020rDJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1584020rDJ.LJ) && this.LJFF == c1584020rDJ.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        IBaseUser iBaseUser = this.LJ;
        return ((iHashCode3 + (iBaseUser != null ? iBaseUser.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionEditTextParam(color=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(", webcastUid=");
        sb.append(this.LIZLLL);
        sb.append(", user=");
        sb.append(this.LJ);
        sb.append(", isFromMentionList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1584020rDJ(int i, String str, String str2, String str3, IBaseUser iBaseUser, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = iBaseUser;
        this.LJFF = z;
    }
}
