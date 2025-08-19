package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01SW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SW {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01SW)) {
            return false;
        }
        C01SW c01sw = (C01SW) obj;
        return Intrinsics.areEqual(this.LIZ, c01sw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01sw.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendResponse(code=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C01SW() {
        this(null, null);
    }

    public C01SW(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
