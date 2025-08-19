package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* renamed from: X.0Fv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409610Fv2 {

    @SerializedName("interval")
    public int LIZ;

    @SerializedName("force")
    public String[] LIZIZ;

    @SerializedName("file_limit")
    public int LIZJ;

    @SerializedName("dir_limit")
    public int LIZLLL;

    @SerializedName("non_active_duration")
    public int LJ;

    @SerializedName("non_active_count")
    public int LJFF;

    @SerializedName("non_active_times")
    public int LJI;

    @SerializedName("too_large_limit")
    public int LJII;

    @SerializedName("non_active_limit")
    public int LJIIIIZZ;

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheStrategy{interval=");
        sb.append(this.LIZ);
        sb.append(", forceList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", fileLimit=");
        sb.append(this.LIZJ);
        sb.append(", dirLimit=");
        sb.append(this.LIZLLL);
        sb.append(", nonActiveDuration=");
        sb.append(this.LJ);
        sb.append(", nonActiveLimit=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
