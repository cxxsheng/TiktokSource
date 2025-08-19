package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RoleInfo {

    @SerializedName("rank_level")
    public String LIZ = "";

    @SerializedName("rank_icon")
    public String LIZIZ = "";

    @SerializedName("score")
    public String LIZJ = "";

    @SerializedName("score_icon")
    public String LIZLLL = "";

    @SerializedName("hero_rank")
    public String LJ = "";

    @SerializedName("hero_rank_icon")
    public String LJFF = "";

    @SerializedName("is_login")
    public Boolean LJI = Boolean.FALSE;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final Boolean isLogin() {
        return this.LJI;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        String str = this.LIZ;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.LIZLLL;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str5 = this.LJ;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        String str6 = this.LJFF;
        if (str6 != null) {
            iHashCode6 = str6.hashCode();
        }
        return i5 + iHashCode6;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(RoleInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.RoleInfo");
        RoleInfo roleInfo = (RoleInfo) obj;
        if (Intrinsics.areEqual(this.LIZ, roleInfo.LIZ) && Intrinsics.areEqual(this.LIZJ, roleInfo.LIZJ) && Intrinsics.areEqual(this.LJ, roleInfo.LJ)) {
            return true;
        }
        return false;
    }
}
