package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C779702uO {

    @SerializedName("core_event_list")
    public List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C779702uO) && Intrinsics.areEqual(this.LIZ, ((C779702uO) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JingXuanAppLogFlushList(eventList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C779702uO() {
        this(null);
    }

    public final void LIZIZ(List<String> list) {
        this.LIZ = list;
    }

    public C779702uO(List<String> list) {
        this.LIZ = list;
    }
}
