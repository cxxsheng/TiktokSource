package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966330b92 {

    @SerializedName("enable_permission_check")
    public final boolean LIZ;

    @SerializedName("skip_permission_check_channel_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966330b92)) {
            return false;
        }
        C966330b92 c966330b92 = (C966330b92) obj;
        return this.LIZ == c966330b92.LIZ && Intrinsics.areEqual(this.LIZIZ, c966330b92.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppVideoAnchorPermissionCheckConfig(enablePermissionCheck=");
        sb.append(this.LIZ);
        sb.append(", skipPermissionCheckChannelList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C966330b92() {
        this(false, CollectionsKt__CollectionsKt.arrayListOf("", "direct_bind", "mp_taskset_center", "mp_shoot"));
    }

    public C966330b92(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
