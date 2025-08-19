package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963490b4S {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1134730fWe LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963490b4S)) {
            return false;
        }
        C963490b4S c963490b4S = (C963490b4S) obj;
        return this.LIZ == c963490b4S.LIZ && Intrinsics.areEqual(this.LIZIZ, c963490b4S.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963490b4S.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1134730fWe c1134730fWe = this.LIZJ;
        return iHashCode + (c1134730fWe != null ? c1134730fWe.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletIncentiveResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1134730fWe LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C963490b4S() {
        this(-1, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C963490b4S(int i, String str, C1134730fWe c1134730fWe) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1134730fWe;
    }
}
