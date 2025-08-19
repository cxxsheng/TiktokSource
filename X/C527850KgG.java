package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527850KgG implements InterfaceC527820KgD {

    @SerializedName("activity_id")
    public final long LIZ;

    @SerializedName("effect_for_all_danmaku")
    public final boolean LIZIZ;

    @SerializedName("effect_danmaku_match_list")
    public final List<String> LIZJ;

    @SerializedName("effect_danmaku_include_list")
    public final List<String> LIZLLL;

    @SerializedName("material_channel")
    public final String LJ;

    @SerializedName("material_list")
    public final List<C527550Kfm> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527850KgG)) {
            return false;
        }
        C527850KgG c527850KgG = (C527850KgG) obj;
        return this.LIZ == c527850KgG.LIZ && this.LIZIZ == c527850KgG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c527850KgG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c527850KgG.LIZLLL) && Intrinsics.areEqual(this.LJ, c527850KgG.LJ) && Intrinsics.areEqual(this.LJFF, c527850KgG.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<C527550Kfm> list3 = this.LJFF;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuEggPlatformConfig(activityId=");
        sb.append(this.LIZ);
        sb.append(", allDanmaku=");
        sb.append(this.LIZIZ);
        sb.append(", equalsKeywords=");
        sb.append(this.LIZJ);
        sb.append(", containsKeywords=");
        sb.append(this.LIZLLL);
        sb.append(", geckoChannel=");
        sb.append(this.LJ);
        sb.append(", materialMap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final List<C527550Kfm> LIZJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC527820KgD
    public final C527840KgF LIZ() {
        return new C527840KgF(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public C527850KgG() {
        this(0L, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), "", null);
    }

    public C527850KgG(long j, boolean z, List<String> list, List<String> list2, String str, List<C527550Kfm> list3) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = str;
        this.LJFF = list3;
    }
}
