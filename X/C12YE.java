package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12YE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YE {

    @SerializedName("mini_back_alert_config")
    public final C12YF LIZ;

    @SerializedName("bottom_sub_title")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12YE)) {
            return false;
        }
        C12YE c12ye = (C12YE) obj;
        return Intrinsics.areEqual(this.LIZ, c12ye.LIZ) && Intrinsics.areEqual(this.LIZIZ, c12ye.LIZIZ);
    }

    public final int hashCode() {
        C12YF c12yf = this.LIZ;
        int iHashCode = (c12yf == null ? 0 : c12yf.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniOptConfigValue(miniBackAlert=");
        sb.append(this.LIZ);
        sb.append(", bottomSubTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C12YF LIZIZ() {
        return this.LIZ;
    }

    public C12YE() {
        this(new C12YF(30L, 2L, 1L), "抖音官方音乐APP");
    }

    public C12YE(C12YF c12yf, String str) {
        this.LIZ = c12yf;
        this.LIZIZ = str;
    }
}
