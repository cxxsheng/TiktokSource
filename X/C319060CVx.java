package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319060CVx {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("user")
    public final C319050CVw LIZIZ;

    @SerializedName("info")
    public final C346570DbY LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319060CVx)) {
            return false;
        }
        C319060CVx c319060CVx = (C319060CVx) obj;
        return Intrinsics.areEqual(this.LIZ, c319060CVx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319060CVx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319060CVx.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C319050CVw c319050CVw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c319050CVw == null ? 0 : c319050CVw.hashCode())) * 31;
        C346570DbY c346570DbY = this.LIZJ;
        return iHashCode2 + (c346570DbY != null ? c346570DbY.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PolarisEventRequestBody(type=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", info=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319060CVx() {
        this(null, null, null);
    }

    public C319060CVx(String str, C319050CVw c319050CVw, C346570DbY c346570DbY) {
        this.LIZ = str;
        this.LIZIZ = c319050CVw;
        this.LIZJ = c346570DbY;
    }
}
