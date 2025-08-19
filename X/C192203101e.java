package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192203101e {

    @SerializedName("lynx_url")
    public final String LIZ;

    @SerializedName("lynx_controller_url")
    public final String LIZIZ;

    @SerializedName("lynx_controller_url_timeout")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192203101e)) {
            return false;
        }
        C192203101e c192203101e = (C192203101e) obj;
        return Intrinsics.areEqual(this.LIZ, c192203101e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c192203101e.LIZIZ) && this.LIZJ == c192203101e.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxDynamicPopViewConfig(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", lynxControllerUrl=");
        sb.append(this.LIZIZ);
        sb.append(", lynxControllerUrlTimeout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C192203101e() {
        this("", "", 5);
    }

    public final boolean LIZLLL() {
        return StringExtKt.isNotNullOrEmpty(this.LIZ);
    }

    public final boolean LJ() {
        String str;
        String str2 = this.LIZ;
        if (str2 == null || str2.length() == 0 || (str = this.LIZIZ) == null || str.length() == 0 || this.LIZJ <= 0) {
            return false;
        }
        return true;
    }

    public C192203101e(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
