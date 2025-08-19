package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133750fV4 {

    @SerializedName("page_name")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("reward_method")
    public final String LIZJ;

    @SerializedName("task_status")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133750fV4)) {
            return false;
        }
        C1133750fV4 c1133750fV4 = (C1133750fV4) obj;
        return Intrinsics.areEqual(this.LIZ, c1133750fV4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133750fV4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133750fV4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133750fV4.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackParams(pageName=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", rewardMethod=");
        sb.append(this.LIZJ);
        sb.append(", taskStatus=");
        sb.append(this.LIZLLL);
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
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1133750fV4() {
        this(null, null, null, null);
    }

    public C1133750fV4(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
