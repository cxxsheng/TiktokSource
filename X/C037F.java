package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037F, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037F {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("black_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037F)) {
            return false;
        }
        C037F c037f = (C037F) obj;
        return Intrinsics.areEqual(this.LIZ, c037f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037f.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageFragmentRecyclePitayaStrategy(enable=");
        sb.append(this.LIZ);
        sb.append(", blackTabList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C037F() {
        this(Boolean.FALSE, null);
    }

    public C037F(Boolean bool, List<String> list) {
        this.LIZ = bool;
        this.LIZIZ = list;
    }
}
