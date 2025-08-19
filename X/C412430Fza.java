package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412430Fza {

    @SerializedName("token")
    public final String LIZ;

    @SerializedName("style_type")
    public final Integer LIZIZ;

    @SerializedName("ad_id")
    public final Long LIZJ;

    @SerializedName("creative_id")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412430Fza)) {
            return false;
        }
        C412430Fza c412430Fza = (C412430Fza) obj;
        return Intrinsics.areEqual(this.LIZ, c412430Fza.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412430Fza.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412430Fza.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c412430Fza.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostBody(token=");
        sb.append(this.LIZ);
        sb.append(", styleType=");
        sb.append(this.LIZIZ);
        sb.append(", adId=");
        sb.append(this.LIZJ);
        sb.append(", creativeId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412430Fza() {
        this(null, null, null, null);
    }

    public C412430Fza(String str, Integer num, Long l, Long l2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = l2;
    }
}
