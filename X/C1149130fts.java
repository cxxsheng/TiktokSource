package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149130fts {

    @SerializedName("amount")
    public final int LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("aggr_info")
    public final C2325908xC LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1149130fts)) {
            return false;
        }
        C1149130fts c1149130fts = (C1149130fts) obj;
        return this.LIZ == c1149130fts.LIZ && Intrinsics.areEqual(this.LIZIZ, c1149130fts.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1149130fts.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C2325908xC c2325908xC = this.LIZJ;
        return iHashCode + (c2325908xC != null ? c2325908xC.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(rewardAmount=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", aggrInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2325908xC LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1149130fts() {
        this(0, null, null);
    }

    public C1149130fts(int i, String str, C2325908xC c2325908xC) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c2325908xC;
    }
}
