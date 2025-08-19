package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19450410wV {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("tip_text")
    public final String LIZIZ;

    @SerializedName("default_max_show_count")
    public final int LIZJ;

    @SerializedName("cancel_recommend_show_tip_interval")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19450410wV)) {
            return false;
        }
        C19450410wV c19450410wV = (C19450410wV) obj;
        return this.LIZ == c19450410wV.LIZ && Intrinsics.areEqual(this.LIZIZ, c19450410wV.LIZIZ) && this.LIZJ == c19450410wV.LIZJ && this.LIZLLL == c19450410wV.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileRecommendTipConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", tipText=");
        sb.append(this.LIZIZ);
        sb.append(", defaultMaxShowCount=");
        sb.append(this.LIZJ);
        sb.append(", cancelRecommendShowTipInterval=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C19450410wV() {
        this(true, "你推荐过的作品，仅互关朋友可见", 3, 24);
    }

    public C19450410wV(boolean z, String str, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
