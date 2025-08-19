package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07y0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2076107y0 {

    @SerializedName("maxCount")
    public final int LIZ;

    @SerializedName("rewardTitles")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2076107y0) {
            return CheckNpe.checkEqual(((C2076107y0) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowRewardVideoAdMethod$JsBridgeParamsModel$RewardAgainConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C2076107y0() {
        this(0, new ArrayList());
    }

    public final boolean LIZLLL() {
        if (this.LIZ >= 1 && (!this.LIZIZ.isEmpty()) && this.LIZIZ.size() <= this.LIZ) {
            return true;
        }
        return false;
    }

    public C2076107y0(int i, List<String> rewardTitles) {
        Intrinsics.checkNotNullParameter(rewardTitles, "rewardTitles");
        this.LIZ = i;
        this.LIZIZ = rewardTitles;
    }
}
