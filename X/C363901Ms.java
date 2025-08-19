package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363901Ms {

    @SerializedName("sensitive_storage_block_list")
    public final List<C364101Mu> LIZ;

    @SerializedName("sensitive_storage_threshold")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C363901Ms)) {
            return false;
        }
        C363901Ms c363901Ms = (C363901Ms) obj;
        return Intrinsics.areEqual(this.LIZ, c363901Ms.LIZ) && Intrinsics.areEqual(this.LIZIZ, c363901Ms.LIZIZ);
    }

    public final int hashCode() {
        List<C364101Mu> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArrayBlockList(blockList=");
        sb.append(this.LIZ);
        sb.append(", threshold=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C364101Mu> LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C363901Ms() {
        this(CollectionsKt__CollectionsKt.emptyList(), -1);
    }

    public C363901Ms(List<C364101Mu> list, Integer num) {
        this.LIZ = list;
        this.LIZIZ = num;
    }
}
