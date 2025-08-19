package com.bytedance.android.ad.sdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UserInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Integer LJI = null;
    public final String LJII = null;
    public final String LJIIIIZZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        return Intrinsics.areEqual(this.LIZ, userInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, userInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, userInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, userInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, userInfo.LJ) && this.LJFF == userInfo.LJFF && Intrinsics.areEqual(this.LJI, userInfo.LJI) && Intrinsics.areEqual(this.LJII, userInfo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, userInfo.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z = this.LJFF;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode5 + i) * 31;
        Integer num = this.LJI;
        int iHashCode6 = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(userId=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", uniqueId=");
        sb.append(this.LIZJ);
        sb.append(", nickName=");
        sb.append(this.LIZLLL);
        sb.append(", avatarUrl=");
        sb.append(this.LJ);
        sb.append(", hasBoundPhone=");
        sb.append(this.LJFF);
        sb.append(", douyinAuthStatus=");
        sb.append(this.LJI);
        sb.append(", douyinOpenId=");
        sb.append(this.LJII);
        sb.append(", secDid=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDouyinAuthStatus() {
        return this.LJI;
    }

    public UserInfo(String str, String str2, String str3, String str4, String str5, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = z;
    }
}
