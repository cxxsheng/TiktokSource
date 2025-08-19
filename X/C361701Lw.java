package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361701Lw {

    @SerializedName("tags")
    public final List<C01M0> LIZ;

    @SerializedName("batch_tags")
    public final Map<Long, C361801Lx> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361701Lw)) {
            return false;
        }
        C361701Lw c361701Lw = (C361701Lw) obj;
        return Intrinsics.areEqual(this.LIZ, c361701Lw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c361701Lw.LIZIZ);
    }

    public final int hashCode() {
        List<C01M0> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<Long, C361801Lx> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomTagsResponse(tagList=");
        sb.append(this.LIZ);
        sb.append(", batchTags=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Long, C361801Lx> LIZ() {
        return this.LIZIZ;
    }

    public C361701Lw() {
        this(new ArrayList(), new LinkedHashMap());
    }

    public C361701Lw(List<C01M0> list, Map<Long, C361801Lx> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
