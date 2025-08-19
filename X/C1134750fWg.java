package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134750fWg {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134750fWg)) {
            return false;
        }
        C1134750fWg c1134750fWg = (C1134750fWg) obj;
        return Intrinsics.areEqual(this.LIZ, c1134750fWg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134750fWg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134750fWg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwipeTaskRewardToast(icon=");
        sb.append(this.LIZ);
        sb.append(", rewardTitle=");
        sb.append(this.LIZIZ);
        sb.append(", rewardDesc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1134750fWg() {
        this(null, null, null);
    }

    public C1134750fWg(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
