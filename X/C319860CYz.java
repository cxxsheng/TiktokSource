package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319860CYz {

    @SerializedName("enable")
    public final Integer LIZ;

    @SerializedName("white_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319860CYz)) {
            return false;
        }
        C319860CYz c319860CYz = (C319860CYz) obj;
        return Intrinsics.areEqual(this.LIZ, c319860CYz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319860CYz.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C319860CYz() {
        this(0, null);
    }

    public C319860CYz(Integer num, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
