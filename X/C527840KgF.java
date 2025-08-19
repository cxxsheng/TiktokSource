package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527840KgF {

    @SerializedName("effect_for_all_danmaku")
    public final boolean LIZ;

    @SerializedName("effect_danmaku_match_list")
    public final List<String> LIZIZ;

    @SerializedName("effect_danmaku_include_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527840KgF)) {
            return false;
        }
        C527840KgF c527840KgF = (C527840KgF) obj;
        return this.LIZ == c527840KgF.LIZ && Intrinsics.areEqual(this.LIZIZ, c527840KgF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c527840KgF.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuEffectRange(allDanmaku=");
        sb.append(this.LIZ);
        sb.append(", equalsKeywords=");
        sb.append(this.LIZIZ);
        sb.append(", containsKeywords=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C527840KgF() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C527840KgF(boolean z, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
