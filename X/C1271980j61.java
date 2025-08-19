package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j61, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271980j61 {

    @SerializedName("command_1")
    public String LIZ;

    @SerializedName("command_2")
    public String LIZIZ;

    @SerializedName("sync_command_1")
    public String LIZJ;

    @SerializedName("sync_command_2")
    public String LIZLLL;

    @SerializedName("sync_retry_option")
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1271980j61)) {
            return false;
        }
        C1271980j61 c1271980j61 = (C1271980j61) obj;
        return Intrinsics.areEqual(this.LIZ, c1271980j61.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1271980j61.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1271980j61.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1271980j61.LIZLLL) && Intrinsics.areEqual(this.LJ, c1271980j61.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AOTRetryConfig(asyncCommand1=");
        sb.append(this.LIZ);
        sb.append(", asyncCommand2=");
        sb.append(this.LIZIZ);
        sb.append(", syncCommand1=");
        sb.append(this.LIZJ);
        sb.append(", syncCommand2=");
        sb.append(this.LIZLLL);
        sb.append(", syncRetryOption=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public C1271980j61() {
        this("", "", "", "", 0);
    }

    public C1271980j61(String str, String str2, String str3, String str4, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
    }
}
