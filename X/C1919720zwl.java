package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919720zwl {

    @SerializedName("skip_num")
    public final int LIZ;

    @SerializedName("limit_num")
    public final int LIZIZ;

    @SerializedName("limit_speed_kb")
    public final int LIZJ;

    @SerializedName("auto_bitrate_set")
    public final C13OK LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919720zwl)) {
            return false;
        }
        C1919720zwl c1919720zwl = (C1919720zwl) obj;
        return this.LIZ == c1919720zwl.LIZ && this.LIZIZ == c1919720zwl.LIZIZ && this.LIZJ == c1919720zwl.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1919720zwl.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        C13OK c13ok = this.LIZLLL;
        return i + (c13ok == null ? 0 : c13ok.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdAutoBitrateSetConfig(skipNum=");
        sb.append(this.LIZ);
        sb.append(", limitNum=");
        sb.append(this.LIZIZ);
        sb.append(", limitSpeedByKB=");
        sb.append(this.LIZJ);
        sb.append(", autoBitrateSet=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public C1919720zwl() {
        this(10, 3, 3000, null);
    }

    public C1919720zwl(int i, int i2, int i3, C13OK c13ok) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = c13ok;
    }
}
