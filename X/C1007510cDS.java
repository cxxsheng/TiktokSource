package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cDS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007510cDS {

    @SerializedName("msg_type")
    public final int LIZ;

    @SerializedName("err_code")
    public final int LIZIZ;

    @SerializedName("err_desc")
    public final String LIZJ;

    @SerializedName("log_id")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1007510cDS)) {
            return false;
        }
        C1007510cDS c1007510cDS = (C1007510cDS) obj;
        return this.LIZ == c1007510cDS.LIZ && this.LIZIZ == c1007510cDS.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1007510cDS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1007510cDS.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBackModel(msgType=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorDesc=");
        sb.append(this.LIZJ);
        sb.append(", logId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1007510cDS() {
        this(-1, 0, "", "");
    }

    public C1007510cDS(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
