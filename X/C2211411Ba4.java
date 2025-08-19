package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ba4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211411Ba4 {

    @SerializedName("lynx_scheme")
    public final String LIZ;

    @SerializedName("render_type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2211411Ba4)) {
            return false;
        }
        C2211411Ba4 c2211411Ba4 = (C2211411Ba4) obj;
        return Intrinsics.areEqual(this.LIZ, c2211411Ba4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2211411Ba4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchaseNativeSiteConfig(lynxScheme=");
        sb.append(this.LIZ);
        sb.append(", render_type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C2211411Ba4() {
        this(null, null);
    }

    public C2211411Ba4(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
