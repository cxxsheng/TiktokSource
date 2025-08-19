package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFF {

    @SerializedName("has_paid")
    public final Boolean LIZ;

    @SerializedName("jump_from")
    public final String LIZIZ;

    @SerializedName("product_id")
    public final String LIZJ;

    @SerializedName("group_id")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DFF)) {
            return false;
        }
        C0DFF c0dff = (C0DFF) obj;
        return Intrinsics.areEqual(this.LIZ, c0dff.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dff.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dff.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dff.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaProductDetailBackModel(hasPaid=");
        sb.append(this.LIZ);
        sb.append(", jumpFrom=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", groupId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C0DFF() {
        this(null, null, null, null);
    }

    public C0DFF(Boolean bool, String str, String str2, String str3) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
