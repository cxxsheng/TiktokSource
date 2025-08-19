package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361601Lv {

    @SerializedName("tags")
    public final List<C362001Lz> LIZ;

    @SerializedName("batch_tags")
    public final Map<Long, C361501Lu> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361601Lv)) {
            return false;
        }
        C361601Lv c361601Lv = (C361601Lv) obj;
        return Intrinsics.areEqual(this.LIZ, c361601Lv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c361601Lv.LIZIZ);
    }

    public final int hashCode() {
        List<C362001Lz> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<Long, C361501Lu> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomTagsResponseV4(tagList=");
        sb.append(this.LIZ);
        sb.append(", batchTags=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Long, C361501Lu> LIZ() {
        return this.LIZIZ;
    }

    public C361601Lv() {
        this(new ArrayList(), new LinkedHashMap());
    }

    public C361601Lv(List<C362001Lz> list, Map<Long, C361501Lu> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
