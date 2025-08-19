package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701860uHN {

    @SerializedName("level1")
    public final C1220580hl7 LIZ;

    @SerializedName("level2")
    public final C1220580hl7 LIZIZ;

    @SerializedName("level3")
    public final C1220580hl7 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1701860uHN)) {
            return false;
        }
        C1701860uHN c1701860uHN = (C1701860uHN) obj;
        return Intrinsics.areEqual(this.LIZ, c1701860uHN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1701860uHN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1701860uHN.LIZJ);
    }

    public final int hashCode() {
        C1220580hl7 c1220580hl7 = this.LIZ;
        int iHashCode = (c1220580hl7 == null ? 0 : c1220580hl7.hashCode()) * 31;
        C1220580hl7 c1220580hl72 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1220580hl72 == null ? 0 : c1220580hl72.hashCode())) * 31;
        C1220580hl7 c1220580hl73 = this.LIZJ;
        return iHashCode2 + (c1220580hl73 != null ? c1220580hl73.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagBean(tag1=");
        sb.append(this.LIZ);
        sb.append(", tag2=");
        sb.append(this.LIZIZ);
        sb.append(", tag3=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1220580hl7 LIZ() {
        return this.LIZ;
    }

    public final C1220580hl7 LIZIZ() {
        return this.LIZIZ;
    }

    public final C1220580hl7 LIZJ() {
        return this.LIZJ;
    }

    public C1701860uHN() {
        this(null, null, null);
    }

    public C1701860uHN(C1220580hl7 c1220580hl7, C1220580hl7 c1220580hl72, C1220580hl7 c1220580hl73) {
        this.LIZ = c1220580hl7;
        this.LIZIZ = c1220580hl72;
        this.LIZJ = c1220580hl73;
    }
}
