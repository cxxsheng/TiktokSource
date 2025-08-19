package X;

import android.graphics.Bitmap;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z1V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884220z1V {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("width")
    public final int LIZIZ;

    @SerializedName("height")
    public final int LIZJ;

    @SerializedName("lynxPaths")
    public final List<String> LIZLLL;

    @SerializedName("bitmapConfig")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1884220z1V)) {
            return false;
        }
        C1884220z1V c1884220z1V = (C1884220z1V) obj;
        return this.LIZ == c1884220z1V.LIZ && this.LIZIZ == c1884220z1V.LIZIZ && this.LIZJ == c1884220z1V.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1884220z1V.LIZLLL) && this.LJ == c1884220z1V.LJ;
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<String> list = this.LIZLLL;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromoteIconPreloadItemConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", _width=");
        sb.append(this.LIZIZ);
        sb.append(", _height=");
        sb.append(this.LIZJ);
        sb.append(", _lynxPaths=");
        sb.append(this.LIZLLL);
        sb.append(", _bitmapConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return UtilityKotlinExtentionsKt.LIZJ(this.LIZJ);
    }

    public final int LJ() {
        return UtilityKotlinExtentionsKt.LIZJ(this.LIZIZ);
    }

    public C1884220z1V() {
        this(false, 50, 50, null, 5);
    }

    public final boolean LJFF() {
        if (this.LIZIZ > 0 && this.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public final Bitmap.Config LIZ() {
        int i = this.LJ;
        if (i == Bitmap.Config.ARGB_8888.ordinal()) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == Bitmap.Config.ALPHA_8.ordinal()) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == Bitmap.Config.RGB_565.ordinal()) {
            return Bitmap.Config.RGB_565;
        }
        return Bitmap.Config.ARGB_8888;
    }

    public C1884220z1V(boolean z, int i, int i2, List<String> list, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = i3;
    }
}
