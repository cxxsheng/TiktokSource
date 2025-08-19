package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2004207mP {

    @SerializedName("static_preload_config")
    public final List<C613960Nvr> LIZ;

    @SerializedName("api_preload_config")
    public final List<C614000Nvv> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2004207mP)) {
            return false;
        }
        C2004207mP c2004207mP = (C2004207mP) obj;
        return Intrinsics.areEqual(this.LIZ, c2004207mP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2004207mP.LIZIZ);
    }

    public final int hashCode() {
        List<C613960Nvr> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C614000Nvv> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImagePreloadConfig(staticPreloadConfig=");
        sb.append(this.LIZ);
        sb.append(", apiPreloadConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C614000Nvv> LIZ() {
        return this.LIZIZ;
    }

    public final List<C613960Nvr> LIZIZ() {
        return this.LIZ;
    }

    public C2004207mP() {
        this(null, null);
    }

    public C2004207mP(List<C613960Nvr> list, List<C614000Nvv> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
