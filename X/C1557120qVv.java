package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557120qVv {

    @SerializedName("errmsg")
    public final String LIZIZ;

    @SerializedName("show_mid_page")
    public final boolean LIZLLL;

    @SerializedName("safe_duration")
    public final long LJ;

    @SerializedName("url")
    public final String LJFF;

    @SerializedName("pagecode")
    public final String LJI;

    @SerializedName("errno")
    public final int LIZ = -1;

    @SerializedName("risk")
    public final int LIZJ = -1;
    public final long LJII = SystemClock.elapsedRealtime();

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final boolean LJII() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LJ > 0 && SystemClock.elapsedRealtime() < this.LJII + (this.LJ * 1000)) {
            return false;
        }
        return true;
    }

    public final boolean LJI() {
        if (LJII() && this.LIZJ == 9 && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("errorCode:");
        sb2.append(this.LIZ);
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("errorMsg:");
        sb3.append(this.LIZIZ);
        sb3.append(", ");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("risk:");
        sb4.append(this.LIZJ);
        sb4.append(", ");
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("showMidPage:");
        sb5.append(this.LIZLLL);
        sb5.append(", ");
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("safeDuration:");
        sb6.append(this.LJ);
        sb6.append(", ");
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("pageCode:");
        sb7.append(this.LJI);
        sb7.append(", ");
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("url:");
        sb8.append(this.LJFF);
        sb.append(StringBuilderCache.release(sb8));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
