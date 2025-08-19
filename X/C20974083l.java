package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20974083l {

    @SerializedName("gecko_address")
    public final String LIZ;

    @SerializedName("width")
    public final int LIZIZ;

    @SerializedName("height")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20974083l)) {
            return false;
        }
        C20974083l c20974083l = (C20974083l) obj;
        return Intrinsics.areEqual(this.LIZ, c20974083l.LIZ) && this.LIZIZ == c20974083l.LIZIZ && this.LIZJ == c20974083l.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoImage(geckoAddress=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20974083l() {
        this(null, 0, 0);
    }

    public C20974083l(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
