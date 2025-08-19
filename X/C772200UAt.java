package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772200UAt {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("threshold")
    public final int LIZIZ;

    @SerializedName("keyext")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C772200UAt)) {
            return false;
        }
        C772200UAt c772200UAt = (C772200UAt) obj;
        return this.LIZ == c772200UAt.LIZ && this.LIZIZ == c772200UAt.LIZIZ && Intrinsics.areEqual(this.LIZJ, c772200UAt.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditSlideSlipEntranceOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", threshold=");
        sb.append(this.LIZIZ);
        sb.append(", kevaKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C772200UAt() {
        this(false, 0, "");
    }

    public C772200UAt(boolean z, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
