package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607000Nkd {

    @SerializedName("has_more")
    public final Boolean LIZ;

    @SerializedName("cursor")
    public final Integer LIZIZ;

    @SerializedName("next_api")
    public final String LIZJ;

    @SerializedName("common_pass_through")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607000Nkd)) {
            return false;
        }
        C607000Nkd c607000Nkd = (C607000Nkd) obj;
        return Intrinsics.areEqual(this.LIZ, c607000Nkd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607000Nkd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c607000Nkd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c607000Nkd.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowExtentionsControlInfoDTO(hasMore=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", nextApi=");
        sb.append(this.LIZJ);
        sb.append(", commonPassThrough=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C607000Nkd() {
        this(Boolean.FALSE, null, null, null);
    }

    public C607000Nkd(Boolean bool, Integer num, String str, String str2) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
