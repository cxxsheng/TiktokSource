package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CX4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CX4 {

    @SerializedName("reverse_enter_from_list")
    public List<String> LIZ;

    @SerializedName("bar_name_white_list")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CX4)) {
            return false;
        }
        C0CX4 c0cx4 = (C0CX4) obj;
        return Intrinsics.areEqual(this.LIZ, c0cx4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cx4.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(reverseEnterFromList=");
        sb.append(this.LIZ);
        sb.append(", barNameWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C0CX4() {
        this(null, null);
    }

    public C0CX4(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
