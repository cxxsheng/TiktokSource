package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220580hl7 {

    @SerializedName("tag_id")
    public final Object LIZ;

    @SerializedName("prob")
    public final Object LIZIZ;

    @SerializedName("tag_name")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1220580hl7)) {
            return false;
        }
        C1220580hl7 c1220580hl7 = (C1220580hl7) obj;
        return Intrinsics.areEqual(this.LIZ, c1220580hl7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1220580hl7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1220580hl7.LIZJ);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerTag(tagId=");
        sb.append(this.LIZ);
        sb.append(", prob=");
        sb.append(this.LIZIZ);
        sb.append(", tagName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public C1220580hl7() {
        this(null, null, null);
    }

    public C1220580hl7(Object obj, Object obj2, String str) {
        this.LIZ = obj;
        this.LIZIZ = obj2;
        this.LIZJ = str;
    }
}
