package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dS5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055020dS5 {
    public String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final User LJFF;
    public final int LJII;
    public final String LJI = "";
    public C1055130dSG LJIIIIZZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1055020dS5)) {
            return false;
        }
        C1055020dS5 c1055020dS5 = (C1055020dS5) obj;
        return Intrinsics.areEqual(this.LIZ, c1055020dS5.LIZ) && this.LIZIZ == c1055020dS5.LIZIZ && this.LIZJ == c1055020dS5.LIZJ && this.LIZLLL == c1055020dS5.LIZLLL && Intrinsics.areEqual(this.LJ, c1055020dS5.LJ) && Intrinsics.areEqual(this.LJFF, c1055020dS5.LJFF) && Intrinsics.areEqual(this.LJI, c1055020dS5.LJI) && this.LJII == c1055020dS5.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1055020dS5.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        User user = this.LJFF;
        int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJII) * 31;
        C1055130dSG c1055130dSG = this.LJIIIIZZ;
        return iHashCode4 + (c1055130dSG != null ? c1055130dSG.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionInput4I18nParams(enterMethod=");
        sb.append(this.LIZ);
        sb.append(", inputLength=");
        sb.append(this.LIZIZ);
        sb.append(", nicknameLength=");
        sb.append(this.LIZJ);
        sb.append(", rank=");
        sb.append(this.LIZLLL);
        sb.append(", searchKey=");
        sb.append(this.LJ);
        sb.append(", mentionedUser=");
        sb.append(this.LJFF);
        sb.append(", searchId=");
        sb.append(this.LJI);
        sb.append(", imprPosi=");
        sb.append(this.LJII);
        sb.append(", managerContext=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1055020dS5(String str, int i, int i2, int i3, String str2, User user, int i4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
        this.LJFF = user;
        this.LJII = i4;
    }
}
