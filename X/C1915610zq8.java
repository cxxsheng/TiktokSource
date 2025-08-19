package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915610zq8 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("prefetchConfigList")
    public final List<String> LIZIZ;

    @SerializedName("asyncLoad")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1915610zq8)) {
            return false;
        }
        C1915610zq8 c1915610zq8 = (C1915610zq8) obj;
        return this.LIZ == c1915610zq8.LIZ && Intrinsics.areEqual(this.LIZIZ, c1915610zq8.LIZIZ) && this.LIZJ == c1915610zq8.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiImagePreloadToMemOptions(enable=");
        sb.append(this.LIZ);
        sb.append(", configList=");
        sb.append(this.LIZIZ);
        sb.append(", asyncLoad=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1915610zq8(boolean z, List<String> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
    }
}
