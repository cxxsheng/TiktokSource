package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319850CYy {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("white_type_list")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319850CYy)) {
            return false;
        }
        C319850CYy c319850CYy = (C319850CYy) obj;
        return this.LIZ == c319850CYy.LIZ && Intrinsics.areEqual(this.LIZIZ, c319850CYy.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", whiteTypeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C319850CYy() {
        this(false, null);
    }

    public C319850CYy(boolean z, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
