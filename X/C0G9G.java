package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G9G {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("birthday")
    public final String LIZJ;

    @SerializedName("gender")
    public final Integer LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G9G)) {
            return false;
        }
        C0G9G c0g9g = (C0G9G) obj;
        return Intrinsics.areEqual(this.LIZ, c0g9g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g9g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g9g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0g9g.LIZLLL) && Intrinsics.areEqual(this.LJ, c0g9g.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Extra extra = this.LJ;
        return iHashCode4 + (extra != null ? extra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChildInfoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", birthday=");
        sb.append(this.LIZJ);
        sb.append(", gender=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Extra LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C0G9G() {
        this(null, null, null, null, null);
    }

    public C0G9G(Integer num, String str, String str2, Integer num2, Extra extra) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num2;
        this.LJ = extra;
    }
}
