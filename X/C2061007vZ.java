package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061007vZ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZIZ;

    @SerializedName("host_list")
    public final List<String> LIZJ;

    @SerializedName("host_config_version")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2061007vZ)) {
            return false;
        }
        C2061007vZ c2061007vZ = (C2061007vZ) obj;
        return this.LIZ == c2061007vZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c2061007vZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2061007vZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2061007vZ.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientAIFeatureConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append((Object) this.LIZIZ);
        sb.append(", hostList=");
        sb.append(this.LIZJ);
        sb.append(", hostConfigVersion=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2061007vZ() {
        this(false, null, CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public C2061007vZ(boolean z, String str, List<String> hostList, String str2) {
        Intrinsics.checkNotNullParameter(hostList, "hostList");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = hostList;
        this.LIZLLL = str2;
    }
}
