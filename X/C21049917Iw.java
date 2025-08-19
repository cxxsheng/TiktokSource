package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21049917Iw {
    public final String LIZ;
    public final IImageModel LIZIZ;
    public final Integer LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21049917Iw)) {
            return false;
        }
        C21049917Iw c21049917Iw = (C21049917Iw) obj;
        return Intrinsics.areEqual(this.LIZ, c21049917Iw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21049917Iw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21049917Iw.LIZJ) && this.LIZLLL == c21049917Iw.LIZLLL && this.LJ == c21049917Iw.LJ && Intrinsics.areEqual(this.LJFF, c21049917Iw.LJFF) && Intrinsics.areEqual(this.LJI, c21049917Iw.LJI) && Intrinsics.areEqual(this.LJII, c21049917Iw.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IImageModel iImageModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = num == null ? 0 : num.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteUserInfo(nickName=");
        sb.append(this.LIZ);
        sb.append(", userAvatar=");
        sb.append(this.LIZIZ);
        sb.append(", gender=");
        sb.append(this.LIZJ);
        sb.append(", followStatus=");
        sb.append(this.LIZLLL);
        sb.append(", followCount=");
        sb.append(this.LJ);
        sb.append(", gameName=");
        sb.append(this.LJFF);
        sb.append(", gameText=");
        sb.append(this.LJI);
        sb.append(", innerDialogTitle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21049917Iw(String str, IImageModel iImageModel, Integer num, long j, long j2, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = iImageModel;
        this.LIZJ = num;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
    }
}
