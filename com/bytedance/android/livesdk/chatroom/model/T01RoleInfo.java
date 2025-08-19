package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class T01RoleInfo {

    @SerializedName("is_login")
    public boolean LIZ;

    @SerializedName("role_name")
    public String LIZIZ;

    @SerializedName("role_icon")
    public String LIZJ;

    @SerializedName("role_tag")
    public String LIZLLL;

    @SerializedName("un_login_icon")
    public String LJ;

    @SerializedName("un_login_title")
    public String LJFF;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean isLogin() {
        return this.LIZ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i2 + iHashCode3;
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
        if (!Intrinsics.areEqual(T01RoleInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.T01RoleInfo");
        T01RoleInfo t01RoleInfo = (T01RoleInfo) obj;
        if (Intrinsics.areEqual(this.LIZIZ, t01RoleInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, t01RoleInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, t01RoleInfo.LIZLLL)) {
            return true;
        }
        return false;
    }
}
