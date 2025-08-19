package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781450UeK {

    @SerializedName("expression")
    public final List<C0CYS> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C781450UeK) && Intrinsics.areEqual(this.LIZ, ((C781450UeK) obj).LIZ);
    }

    public final int hashCode() {
        List<C0CYS> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConditionBlock(block=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0CYS> LIZ() {
        return this.LIZ;
    }

    public C781450UeK() {
        this(null);
    }

    public C781450UeK(List<C0CYS> list) {
        this.LIZ = list;
    }
}
