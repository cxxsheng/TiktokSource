package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C428201en {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("total")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C428201en)) {
            return false;
        }
        C428201en c428201en = (C428201en) obj;
        return this.LIZ == c428201en.LIZ && Intrinsics.areEqual(this.LIZIZ, c428201en.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c428201en.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetAggCardDetail4AnchorResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", total=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public C428201en() {
        this(-1, null, 0);
    }

    public C428201en(int i, String str, Integer num) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = num;
    }
}
