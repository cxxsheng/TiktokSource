package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Zuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918980Zuf {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("interpolator")
    public int LIZIZ;

    @SerializedName("switch_room")
    public boolean LJ;

    @SerializedName("filter_video")
    public boolean LJFF;

    @SerializedName("duration_factor")
    public float LIZJ = 1.0f;

    @SerializedName("max_duration")
    public int LIZLLL = 600;

    @SerializedName("down_distance")
    public float LJI = 0.6f;

    @SerializedName("up_distance")
    public float LJII = 0.4f;

    public final float LIZ() {
        return this.LJI;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final float LJI() {
        return this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[enable:");
        sb.append(this.LIZ);
        sb.append(",interpolator:");
        sb.append(this.LIZIZ);
        sb.append(",switchRoom:");
        sb.append(this.LJ);
        sb.append(",filterVideo:");
        sb.append(this.LJFF);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
