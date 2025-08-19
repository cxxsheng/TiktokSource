package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367301Oa {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C367301Oa)) {
            return false;
        }
        C367301Oa c367301Oa = (C367301Oa) obj;
        return Intrinsics.areEqual(this.LIZ, c367301Oa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c367301Oa.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectReturn(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C367301Oa() {
        this(null, null);
    }

    public C367301Oa(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
