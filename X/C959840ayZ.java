package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959840ayZ {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("desc")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959840ayZ)) {
            return false;
        }
        C959840ayZ c959840ayZ = (C959840ayZ) obj;
        return Intrinsics.areEqual(this.LIZ, c959840ayZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959840ayZ.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSharePlaceHolderInfo(type=");
        sb.append(this.LIZ);
        sb.append(", des=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C959840ayZ() {
        this(null, null);
    }

    public C959840ayZ(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
