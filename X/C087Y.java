package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087Y, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087Y {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final JsonElement LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087Y)) {
            return false;
        }
        C087Y c087y = (C087Y) obj;
        return this.LIZ == c087y.LIZ && Intrinsics.areEqual(this.LIZIZ, c087y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c087y.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JsonElement jsonElement = this.LIZJ;
        return iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentDetailResponse(errNo=");
        sb.append(this.LIZ);
        sb.append(", errTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonElement LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C087Y() {
        this(0, null, null);
    }

    public C087Y(int i, String str, JsonElement jsonElement) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = jsonElement;
    }
}
