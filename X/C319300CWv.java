package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319300CWv {

    @SerializedName("small_group_style_types")
    public final List<String> LIZ;

    @SerializedName("big_group_style_types")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319300CWv)) {
            return false;
        }
        C319300CWv c319300CWv = (C319300CWv) obj;
        return Intrinsics.areEqual(this.LIZ, c319300CWv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319300CWv.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(smallGroupStyleTypes=");
        sb.append(this.LIZ);
        sb.append(", bigGroupStyleTypes=");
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

    public C319300CWv() {
        this(null, null);
    }

    public C319300CWv(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
