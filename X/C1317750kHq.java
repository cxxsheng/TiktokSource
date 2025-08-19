package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317750kHq {

    @SerializedName("half_alert")
    public final C777390UUs LIZ;

    @SerializedName("extra_system_remind_max_times")
    public final int LIZIZ;

    @SerializedName("week_freq_limit")
    public final C1317740kHp LIZJ;

    @SerializedName("toast_freq_limit")
    public final C2015507oE LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317750kHq)) {
            return false;
        }
        C1317750kHq c1317750kHq = (C1317750kHq) obj;
        return Intrinsics.areEqual(this.LIZ, c1317750kHq.LIZ) && this.LIZIZ == c1317750kHq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1317750kHq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1317750kHq.LIZLLL);
    }

    public final int hashCode() {
        C777390UUs c777390UUs = this.LIZ;
        int iHashCode = (((c777390UUs == null ? 0 : c777390UUs.hashCode()) * 31) + this.LIZIZ) * 31;
        C1317740kHp c1317740kHp = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1317740kHp == null ? 0 : c1317740kHp.hashCode())) * 31;
        C2015507oE c2015507oE = this.LIZLLL;
        return iHashCode2 + (c2015507oE != null ? c2015507oE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionFrequencyConfig(halfPopup=");
        sb.append(this.LIZ);
        sb.append(", extraSystemRemindMaxTimes=");
        sb.append(this.LIZIZ);
        sb.append(", weekFreqConf=");
        sb.append(this.LIZJ);
        sb.append(", toastFreqConf=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final C777390UUs LIZIZ() {
        return this.LIZ;
    }

    public final C2015507oE LIZJ() {
        return this.LIZLLL;
    }

    public final C1317740kHp LIZLLL() {
        return this.LIZJ;
    }

    public C1317750kHq() {
        this(null, 6, null, null);
    }

    public C1317750kHq(C777390UUs c777390UUs, int i, C1317740kHp c1317740kHp, C2015507oE c2015507oE) {
        this.LIZ = c777390UUs;
        this.LIZIZ = i;
        this.LIZJ = c1317740kHp;
        this.LIZLLL = c2015507oE;
    }
}
