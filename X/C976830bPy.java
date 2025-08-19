package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976830bPy {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("location_permission")
    public final Boolean LIZIZ;

    @SerializedName("cache_time")
    public final Long LIZJ;

    @SerializedName("data")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C976830bPy)) {
            return false;
        }
        C976830bPy c976830bPy = (C976830bPy) obj;
        return Intrinsics.areEqual(this.LIZ, c976830bPy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c976830bPy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c976830bPy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c976830bPy.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeCacheData(userId=");
        sb.append(this.LIZ);
        sb.append(", locationPermission=");
        sb.append(this.LIZIZ);
        sb.append(", cacheTime=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C976830bPy() {
        this("", Boolean.FALSE, 0L, "");
    }

    public C976830bPy(String str, Boolean bool, Long l, String str2) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = l;
        this.LIZLLL = str2;
    }
}
