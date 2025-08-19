package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2060507vU {

    @SerializedName("remove_share_panel_list")
    public List<C1082780eAr> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2060507vU) && Intrinsics.areEqual(this.LIZ, ((C2060507vU) obj).LIZ);
    }

    public final int hashCode() {
        List<C1082780eAr> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoveFromSharePanelRequest(removeSharePanelList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1082780eAr> LIZ() {
        return this.LIZ;
    }

    public C2060507vU() {
        this(null);
    }

    public final void LIZIZ(List<C1082780eAr> list) {
        this.LIZ = list;
    }

    public C2060507vU(List<C1082780eAr> list) {
        this.LIZ = list;
    }
}
