package X;

import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionSchedulerDsl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OUW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OUW {

    @SerializedName("service")
    public final String LIZ;

    @SerializedName("action")
    public final String LIZIZ;

    @SerializedName("params")
    public final String LIZJ;

    @SerializedName("scheduler")
    public final LigoDecisionSchedulerDsl LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OUW)) {
            return false;
        }
        C0OUW c0ouw = (C0OUW) obj;
        return Intrinsics.areEqual(this.LIZ, c0ouw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ouw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ouw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ouw.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl = this.LIZLLL;
        return iHashCode3 + (ligoDecisionSchedulerDsl != null ? ligoDecisionSchedulerDsl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAtomicActionDsl(service=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(", scheduler=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final LigoDecisionSchedulerDsl LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C0OUW(String str, String str2, String str3, LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = ligoDecisionSchedulerDsl;
    }
}
