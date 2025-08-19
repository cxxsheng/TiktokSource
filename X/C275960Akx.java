package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Akx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275960Akx {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("min_in_volume")
    public final float LIZIZ;

    @SerializedName("max_in_volume")
    public final float LIZJ;

    @SerializedName("duration")
    public final int LIZLLL;

    @SerializedName("use_current_volume")
    public final boolean LJ;

    @SerializedName("interpolator")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C275960Akx)) {
            return false;
        }
        C275960Akx c275960Akx = (C275960Akx) obj;
        return this.LIZ == c275960Akx.LIZ && Float.compare(this.LIZIZ, c275960Akx.LIZIZ) == 0 && Float.compare(this.LIZJ, c275960Akx.LIZJ) == 0 && this.LIZLLL == c275960Akx.LIZLLL && this.LJ == c275960Akx.LJ && Intrinsics.areEqual(this.LJFF, c275960Akx.LJFF);
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((((((this.LIZ ? 1231 : 1237) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAudioFadeOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", minInVolume=");
        sb.append(this.LIZIZ);
        sb.append(", maxInVolume=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", useCurVolume=");
        sb.append(this.LJ);
        sb.append(", interpolator=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C275960Akx() {
        this(false, 0.0f, 1.0f, 400, false, "default");
    }

    public C275960Akx(boolean z, float f, float f2, int i, boolean z2, String str) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = i;
        this.LJ = z2;
        this.LJFF = str;
    }
}
