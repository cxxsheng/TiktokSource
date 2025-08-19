package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410440FwN {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1149070ftm LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410440FwN)) {
            return false;
        }
        C410440FwN c410440FwN = (C410440FwN) obj;
        return this.LIZ == c410440FwN.LIZ && Intrinsics.areEqual(this.LIZIZ, c410440FwN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c410440FwN.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1149070ftm c1149070ftm = this.LIZJ;
        return iHashCode + (c1149070ftm != null ? c1149070ftm.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitationAdTreasureBoxResponse(errNo=");
        sb.append(this.LIZ);
        sb.append(", errTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1149070ftm LIZ() {
        return this.LIZJ;
    }

    public C410440FwN() {
        this(0, null, null);
    }

    public C410440FwN(int i, String str, C1149070ftm c1149070ftm) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1149070ftm;
    }
}
