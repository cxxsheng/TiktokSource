package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0enW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106750enW {

    @SerializedName("feed_follow_task")
    public final C1106280eml LIZ;

    @SerializedName("im_share_task")
    public final C1GPR LIZIZ;

    @SerializedName("feed_comment_inspire")
    public final C536701wI LIZJ;

    @SerializedName("is_comment_inspire_strategy_a")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1106750enW)) {
            return false;
        }
        C1106750enW c1106750enW = (C1106750enW) obj;
        return Intrinsics.areEqual(this.LIZ, c1106750enW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1106750enW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1106750enW.LIZJ) && this.LIZLLL == c1106750enW.LIZLLL;
    }

    public final int hashCode() {
        C1106280eml c1106280eml = this.LIZ;
        int iHashCode = (c1106280eml == null ? 0 : c1106280eml.hashCode()) * 31;
        C1GPR c1gpr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1gpr == null ? 0 : c1gpr.hashCode())) * 31;
        C536701wI c536701wI = this.LIZJ;
        return ((iHashCode2 + (c536701wI != null ? c536701wI.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoldSocialInfo(feedFollowTask=");
        sb.append(this.LIZ);
        sb.append(", imShareTask=");
        sb.append(this.LIZIZ);
        sb.append(", feedCommentTask=");
        sb.append(this.LIZJ);
        sb.append(", commentInspireStrategyA=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1GPR LIZ() {
        return this.LIZIZ;
    }

    public C1106750enW() {
        this(new C1106280eml(null, null, null), null, null, 0);
    }

    public C1106750enW(C1106280eml c1106280eml, C1GPR c1gpr, C536701wI c536701wI, int i) {
        this.LIZ = c1106280eml;
        this.LIZIZ = c1gpr;
        this.LIZJ = c536701wI;
        this.LIZLLL = i;
    }
}
