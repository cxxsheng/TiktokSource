package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127390fKo {

    @SerializedName("enable_pay_tribute_ug")
    public boolean LIZ;

    @SerializedName("pay_tribute_page")
    public String[] LIZIZ;

    @SerializedName("block_video_type")
    public String[] LIZJ;

    @SerializedName("silent_timing_request_interval_ts")
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1127390fKo)) {
            return false;
        }
        C1127390fKo c1127390fKo = (C1127390fKo) obj;
        return this.LIZ == c1127390fKo.LIZ && Intrinsics.areEqual(this.LIZIZ, c1127390fKo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1127390fKo.LIZJ) && this.LIZLLL == c1127390fKo.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String[] strArr = this.LIZIZ;
        int iHashCode = (i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.LIZJ;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayTributeUGData(isEnablePayTribute=");
        sb.append(this.LIZ);
        sb.append(", payTributePageArray=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", blockVideoTypeArray=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", silentTimingInterval=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZJ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C1127390fKo() {
        this(true, new String[]{"homepage.recommend", "homepage.follow", "homepage.nearby", "detail", "search.general", "search.video", "friend", "nearby"}, new String[]{"anti_addiction"}, 3600);
    }

    public C1127390fKo(boolean z, String[] strArr, String[] strArr2, int i) {
        this.LIZ = z;
        this.LIZIZ = strArr;
        this.LIZJ = strArr2;
        this.LIZLLL = i;
    }
}
