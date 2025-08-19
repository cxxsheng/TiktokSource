package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712680uYp {
    public final String LIZ;
    public final String LIZIZ;
    public final IMUser LIZJ;
    public final IMMember LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1712680uYp)) {
            return false;
        }
        C1712680uYp c1712680uYp = (C1712680uYp) obj;
        return Intrinsics.areEqual(this.LIZ, c1712680uYp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1712680uYp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1712680uYp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1712680uYp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1712680uYp.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        IMUser iMUser = this.LIZJ;
        int iHashCode2 = (iHashCode + (iMUser == null ? 0 : iMUser.hashCode())) * 31;
        IMMember iMMember = this.LIZLLL;
        return ((iHashCode2 + (iMMember != null ? iMMember.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FindShowNameResult(uid=");
        sb.append(this.LIZ);
        sb.append(", showName=");
        sb.append(this.LIZIZ);
        sb.append(", imUser=");
        sb.append(this.LIZJ);
        sb.append(", imMember=");
        sb.append(this.LIZLLL);
        sb.append(", nameTypeForMob=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1712680uYp(String uid, String showName, IMUser iMUser, IMMember iMMember, String nameTypeForMob) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(showName, "showName");
        Intrinsics.checkNotNullParameter(nameTypeForMob, "nameTypeForMob");
        this.LIZ = uid;
        this.LIZIZ = showName;
        this.LIZJ = iMUser;
        this.LIZLLL = iMMember;
        this.LJ = nameTypeForMob;
    }
}
