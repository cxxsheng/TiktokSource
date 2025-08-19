package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980490bVs {

    @SerializedName("send_award_config_list")
    public List<C1695450u72> LIZ;

    @SerializedName("ui_config")
    public C1695580u7F LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980490bVs)) {
            return false;
        }
        C980490bVs c980490bVs = (C980490bVs) obj;
        return Intrinsics.areEqual(this.LIZ, c980490bVs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c980490bVs.LIZIZ);
    }

    public final int hashCode() {
        List<C1695450u72> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1695580u7F c1695580u7F = this.LIZIZ;
        return iHashCode + (c1695580u7F != null ? c1695580u7F.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendAwardConfig(list=");
        sb.append(this.LIZ);
        sb.append(", uiConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C980490bVs() {
        this(null, null);
    }

    public C980490bVs(List<C1695450u72> list, C1695580u7F c1695580u7F) {
        this.LIZ = list;
        this.LIZIZ = c1695580u7F;
    }
}
