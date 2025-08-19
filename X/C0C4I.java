package X;

import com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4I, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C4I {

    @SerializedName("tab_list")
    public final List<VideoTab> LIZ;

    @SerializedName("default_type")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0C4I)) {
            return false;
        }
        C0C4I c0c4i = (C0C4I) obj;
        return Intrinsics.areEqual(this.LIZ, c0c4i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0c4i.LIZIZ);
    }

    public final int hashCode() {
        List<VideoTab> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTabRequestResponse(tabList=");
        sb.append(this.LIZ);
        sb.append(", defaultType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final List<VideoTab> LIZIZ() {
        return this.LIZ;
    }

    public C0C4I() {
        this(null, null);
    }

    public C0C4I(List<VideoTab> list, Integer num) {
        this.LIZ = list;
        this.LIZIZ = num;
    }
}
