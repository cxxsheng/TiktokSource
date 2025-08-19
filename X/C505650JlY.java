package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505650JlY {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C505610JlU LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505650JlY)) {
            return false;
        }
        C505650JlY c505650JlY = (C505650JlY) obj;
        return this.LIZ == c505650JlY.LIZ && Intrinsics.areEqual(this.LIZIZ, c505650JlY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c505650JlY.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C505610JlU c505610JlU = this.LIZJ;
        return iHashCode + (c505610JlU != null ? c505610JlU.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DreaminaGetShareIdResponse(errNo=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C505610JlU LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C505650JlY() {
        this(-1, null, null);
    }

    public C505650JlY(int i, String str, C505610JlU c505610JlU) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c505610JlU;
    }
}
