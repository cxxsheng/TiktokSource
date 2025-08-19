package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919050zvg {

    @SerializedName("with_background")
    public final boolean LIZ;

    @SerializedName("background_color")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919050zvg)) {
            return false;
        }
        C1919050zvg c1919050zvg = (C1919050zvg) obj;
        return this.LIZ == c1919050zvg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1919050zvg.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QRConfig(withBackGround=");
        sb.append(this.LIZ);
        sb.append(", backgroundColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C1919050zvg() {
        this(false, null);
    }

    public C1919050zvg(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
