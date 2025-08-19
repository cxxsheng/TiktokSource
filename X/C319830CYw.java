package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319830CYw {

    @SerializedName("enable")
    public Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319830CYw) && Intrinsics.areEqual(this.LIZ, ((C319830CYw) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C319830CYw() {
        this(0);
    }

    public C319830CYw(Integer num) {
        this.LIZ = num;
    }
}
