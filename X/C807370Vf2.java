package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807370Vf2 {

    @SerializedName("task_cache_time")
    public final long LIZ;

    @SerializedName("clear_cache_task")
    public final List<String> LIZIZ;

    @SerializedName("hit_tasks")
    public final List<C807390Vf4> LIZJ;

    @SerializedName("account_safety_status_default_config")
    public final C807540VfJ LIZLLL;

    @SerializedName("hit_operational_strategy")
    public final C807380Vf3 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C807370Vf2)) {
            return false;
        }
        C807370Vf2 c807370Vf2 = (C807370Vf2) obj;
        return this.LIZ == c807370Vf2.LIZ && Intrinsics.areEqual(this.LIZIZ, c807370Vf2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c807370Vf2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c807370Vf2.LIZLLL) && Intrinsics.areEqual(this.LJ, c807370Vf2.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C807390Vf4> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C807540VfJ c807540VfJ = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c807540VfJ == null ? 0 : c807540VfJ.hashCode())) * 31;
        C807380Vf3 c807380Vf3 = this.LJ;
        return iHashCode3 + (c807380Vf3 != null ? c807380Vf3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountCredentialGuideRuleModel(taskValidTime=");
        sb.append(this.LIZ);
        sb.append(", clearCacheTask=");
        sb.append(this.LIZIZ);
        sb.append(", popTaskList=");
        sb.append(this.LIZJ);
        sb.append(", defaultAccountSafetyStatusConfig=");
        sb.append(this.LIZLLL);
        sb.append(", redDotTask=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final C807540VfJ LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C807390Vf4> LIZJ() {
        return this.LIZJ;
    }

    public final C807380Vf3 LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public C807370Vf2() {
        this(-1L, CollectionsKt__CollectionsKt.emptyList(), null, null, null);
    }

    public C807370Vf2(long j, List<String> list, List<C807390Vf4> list2, C807540VfJ c807540VfJ, C807380Vf3 c807380Vf3) {
        this.LIZ = j;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = c807540VfJ;
        this.LJ = c807380Vf3;
    }
}
