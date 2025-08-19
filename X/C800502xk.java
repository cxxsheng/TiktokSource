package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C800502xk {

    @SerializedName(Scene.SCENE_SERVICE)
    public final Integer LIZ;

    @SerializedName("current_tab_ids")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C800502xk)) {
            return false;
        }
        C800502xk c800502xk = (C800502xk) obj;
        return Intrinsics.areEqual(this.LIZ, c800502xk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c800502xk.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshFeedTabParams(scene=");
        sb.append(this.LIZ);
        sb.append(", currentTabIds=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C800502xk() {
        this(null, null);
    }

    public C800502xk(Integer num, List<Integer> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
