package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104420ejl {

    @SerializedName("task_rule_matcher")
    public C1104410ejk LIZ;

    @SerializedName("evade_rule")
    public C1104410ejk LIZIZ;

    @SerializedName("display_without_countdown")
    public C1104410ejk LIZJ;

    @SerializedName("video_type_to_max_second")
    public Map<String, Integer> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104420ejl)) {
            return false;
        }
        C1104420ejl c1104420ejl = (C1104420ejl) obj;
        return Intrinsics.areEqual(this.LIZ, c1104420ejl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104420ejl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104420ejl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104420ejl.LIZLLL);
    }

    public final int hashCode() {
        C1104410ejk c1104410ejk = this.LIZ;
        int iHashCode = (c1104410ejk == null ? 0 : c1104410ejk.hashCode()) * 31;
        C1104410ejk c1104410ejk2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1104410ejk2 == null ? 0 : c1104410ejk2.hashCode())) * 31;
        C1104410ejk c1104410ejk3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1104410ejk3 == null ? 0 : c1104410ejk3.hashCode())) * 31;
        Map<String, Integer> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TotalRule(task_rule_matcher=");
        sb.append(this.LIZ);
        sb.append(", evade_rule=");
        sb.append(this.LIZIZ);
        sb.append(", displayWithoutCountdown=");
        sb.append(this.LIZJ);
        sb.append(", videoTypeToMaxSecond=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104410ejk LIZ() {
        return this.LIZJ;
    }

    public final C1104410ejk LIZIZ() {
        return this.LIZIZ;
    }

    public final C1104410ejk LIZJ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZLLL() {
        return this.LIZLLL;
    }

    public C1104420ejl() {
        this(new C1104410ejk(null, CollectionsKt__CollectionsKt.arrayListOf("recommend", "nearby", "study", "follow", "friend_moment"), null), new C1104410ejk(CollectionsKt__CollectionsKt.arrayListOf("interact", "all_ad", "leader", "gov", "landscape", "story", "multiImage", "playlet", "longVideo", "anti_addiction"), null, new C1104450ejo(true, false)), null, null);
    }

    public C1104420ejl(C1104410ejk c1104410ejk, C1104410ejk c1104410ejk2, C1104410ejk c1104410ejk3, Map<String, Integer> map) {
        this.LIZ = c1104410ejk;
        this.LIZIZ = c1104410ejk2;
        this.LIZJ = c1104410ejk3;
        this.LIZLLL = map;
    }
}
