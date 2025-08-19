package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4A, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4A {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("log_id")
    public final String LIZJ;

    @SerializedName("data")
    public final C0Z4B LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z4A)) {
            return false;
        }
        C0Z4A c0z4a = (C0Z4A) obj;
        return Intrinsics.areEqual(this.LIZ, c0z4a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z4a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0z4a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0z4a.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0Z4B c0z4b = this.LIZLLL;
        return iHashCode3 + (c0z4b != null ? c0z4b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewestCommentResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", logId=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0Z4B LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0Z4A() {
        this(null, null, null, null);
    }

    public C0Z4A(Integer num, String str, String str2, C0Z4B c0z4b) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c0z4b;
    }
}
