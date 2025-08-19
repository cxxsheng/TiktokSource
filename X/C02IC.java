package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02IC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IC {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("schema_url")
    public final String LIZIZ;

    @SerializedName("type")
    public final Integer LIZJ;

    @SerializedName("tag")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02IC)) {
            return false;
        }
        C02IC c02ic = (C02IC) obj;
        return Intrinsics.areEqual(this.LIZ, c02ic.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02ic.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02ic.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c02ic.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwardButton(text=");
        sb.append(this.LIZ);
        sb.append(", schemaUrl=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C02IC() {
        this(null, null, null, null);
    }

    public C02IC(String str, String str2, Integer num, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
    }
}
