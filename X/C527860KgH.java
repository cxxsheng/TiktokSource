package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527860KgH implements InterfaceC527820KgD {

    @SerializedName("activity_id")
    public final long LIZ;

    @SerializedName("effect_for_all_danmaku")
    public final boolean LIZIZ;

    @SerializedName("effect_danmaku_match_list")
    public final List<String> LIZJ;

    @SerializedName("effect_danmaku_include_list")
    public final List<String> LIZLLL;

    @SerializedName("material_list")
    public final List<C527540Kfl> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527860KgH)) {
            return false;
        }
        C527860KgH c527860KgH = (C527860KgH) obj;
        return this.LIZ == c527860KgH.LIZ && this.LIZIZ == c527860KgH.LIZIZ && Intrinsics.areEqual(this.LIZJ, c527860KgH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c527860KgH.LIZLLL) && Intrinsics.areEqual(this.LJ, c527860KgH.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C527540Kfl> list3 = this.LJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuPendantPlatformConfig(activityId=");
        sb.append(this.LIZ);
        sb.append(", allDanmaku=");
        sb.append(this.LIZIZ);
        sb.append(", equalsKeywords=");
        sb.append(this.LIZJ);
        sb.append(", containsKeywords=");
        sb.append(this.LIZLLL);
        sb.append(", materialList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final List<C527540Kfl> LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC527820KgD
    public final C527840KgF LIZ() {
        return new C527840KgF(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public C527860KgH() {
        this(0L, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public C527860KgH(long j, boolean z, List<String> list, List<String> list2, List<C527540Kfl> list3) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
    }
}
