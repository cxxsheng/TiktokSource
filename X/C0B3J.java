package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B3J, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3J {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("duration")
    public int LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0B3J)) {
            return false;
        }
        C0B3J c0b3j = (C0B3J) obj;
        return this.LIZ == c0b3j.LIZ && this.LIZIZ == c0b3j.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0b3j.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveHistoryPopConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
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

    public C0B3J() {
        this(false, 5, "直播观看记录在这里");
    }

    public C0B3J(boolean z, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
