package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367401Ob {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C367401Ob)) {
            return false;
        }
        C367401Ob c367401Ob = (C367401Ob) obj;
        return Intrinsics.areEqual(this.LIZ, c367401Ob.LIZ) && Intrinsics.areEqual(this.LIZIZ, c367401Ob.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicReturn(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C367401Ob() {
        this(null, null);
    }

    public C367401Ob(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
