package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844510xzS<T> {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("data")
    public final T LIZIZ;

    @SerializedName("message")
    public final String LIZJ;

    @SerializedName("prompts")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844510xzS)) {
            return false;
        }
        C1844510xzS c1844510xzS = (C1844510xzS) obj;
        return this.LIZ == c1844510xzS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1844510xzS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1844510xzS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1844510xzS.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        T t2 = this.LIZIZ;
        int iHashCode = (i + (t2 == null ? 0 : t2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatGeneralResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", message=");
        sb.append(this.LIZJ);
        sb.append(", prompts=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1844510xzS() {
        this(-1, null, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C1844510xzS(int i, T t2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = t2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
