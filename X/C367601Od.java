package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367601Od {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C367601Od)) {
            return false;
        }
        C367601Od c367601Od = (C367601Od) obj;
        return Intrinsics.areEqual(this.LIZ, c367601Od.LIZ) && Intrinsics.areEqual(this.LIZIZ, c367601Od.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateReturn(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C367601Od() {
        this(null, null);
    }

    public C367601Od(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
