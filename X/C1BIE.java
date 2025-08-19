package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BIE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BIE {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("version")
    public final int LIZIZ;

    @SerializedName("enter_c2_count")
    public final int LIZJ;

    @SerializedName("c2_stay_time")
    public final int LIZLLL;

    @SerializedName("guide_count")
    public final int LJ;

    @SerializedName("bubble_id")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BIE)) {
            return false;
        }
        C1BIE c1bie = (C1BIE) obj;
        return this.LIZ == c1bie.LIZ && this.LIZIZ == c1bie.LIZIZ && this.LIZJ == c1bie.LIZJ && this.LIZLLL == c1bie.LIZLLL && this.LJ == c1bie.LJ && Intrinsics.areEqual(this.LJFF, c1bie.LJFF);
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2HomePageLongPressConditionGuideConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", enterC2Count=");
        sb.append(this.LIZJ);
        sb.append(", c2StayTime=");
        sb.append(this.LIZLLL);
        sb.append(", guideCount=");
        sb.append(this.LJ);
        sb.append(", bubbleId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public C1BIE() {
        this(0, 0, 0, 0, 0, "");
    }

    public C1BIE(int i, int i2, int i3, int i4, int i5, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = str;
    }
}
