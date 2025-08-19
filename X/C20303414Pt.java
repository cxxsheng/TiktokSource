package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20303414Pt {

    @SerializedName("strategy_version")
    public final int LIZ;

    @SerializedName("max_bitrate")
    public final int LIZIZ;

    @SerializedName("max_first_frame_duration")
    public final long LIZJ;

    @SerializedName("definitions")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20303414Pt)) {
            return false;
        }
        C20303414Pt c20303414Pt = (C20303414Pt) obj;
        return this.LIZ == c20303414Pt.LIZ && this.LIZIZ == c20303414Pt.LIZIZ && this.LIZJ == c20303414Pt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20303414Pt.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LIZLLL;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoABRStrategyConfig(strategyVersion=");
        sb.append(this.LIZ);
        sb.append(", maxBitrate=");
        sb.append(this.LIZIZ);
        sb.append(", maxFirstFrameDuration=");
        sb.append(this.LIZJ);
        sb.append(", definitions=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C20303414Pt() {
        this(0, UserPublishActiveness.INVALID_VALUE, ImSdkSlowDbOpCostLimitSettings.DEFAULT, null);
    }

    public C20303414Pt(int i, int i2, long j, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = list;
    }
}
