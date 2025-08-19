package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1668, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1668 {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("feedback_info")
    public final String LIZIZ;

    @SerializedName("feedback_text")
    public final String LIZJ;

    @SerializedName("feedback_type_string_for_tracking")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1668)) {
            return false;
        }
        AnonymousClass1668 anonymousClass1668 = (AnonymousClass1668) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1668.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1668.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1668.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1668.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoiFeedBackStruct(url=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public AnonymousClass1668() {
        this(null, null, null, null);
    }

    public AnonymousClass1668(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
