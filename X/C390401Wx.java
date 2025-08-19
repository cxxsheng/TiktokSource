package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C390401Wx {

    @SerializedName("cold_launch_limit")
    public final Long LIZ;

    @SerializedName("compensate_page_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390401Wx)) {
            return false;
        }
        C390401Wx c390401Wx = (C390401Wx) obj;
        return Intrinsics.areEqual(this.LIZ, c390401Wx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c390401Wx.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraConfig(coldLaunchLimit=");
        sb.append(this.LIZ);
        sb.append(", compensatePageList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C390401Wx() {
        this(null, null);
    }

    public C390401Wx(Long l, List<String> list) {
        this.LIZ = l;
        this.LIZIZ = list;
    }
}
