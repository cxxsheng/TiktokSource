package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19655711oW {

    @SerializedName("android_package_name")
    public final String LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("enable_internal_entrance")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19655711oW)) {
            return false;
        }
        C19655711oW c19655711oW = (C19655711oW) obj;
        return Intrinsics.areEqual(this.LIZ, c19655711oW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19655711oW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19655711oW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19655711oW.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCommentTabData(packageName=");
        sb.append(this.LIZ);
        sb.append(", gameId=");
        sb.append(this.LIZIZ);
        sb.append(", gameName=");
        sb.append(this.LIZJ);
        sb.append(", enableInternalEntrance=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C19655711oW() {
        this(null, null, null, null);
    }

    public C19655711oW(String str, String str2, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
    }
}
