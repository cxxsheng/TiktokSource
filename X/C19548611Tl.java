package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19548611Tl {

    @SerializedName("os")
    public final String LIZ;

    @SerializedName("harmony_ver")
    public final String LIZIZ;

    @SerializedName("pure_mode")
    public final boolean LIZJ;

    @SerializedName("pure_enhanced_mode")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19548611Tl)) {
            return false;
        }
        C19548611Tl c19548611Tl = (C19548611Tl) obj;
        return Intrinsics.areEqual(this.LIZ, c19548611Tl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19548611Tl.LIZIZ) && this.LIZJ == c19548611Tl.LIZJ && this.LIZLLL == c19548611Tl.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HijackDeviceInfo(os=");
        sb.append(this.LIZ);
        sb.append(", harmonyVersion=");
        sb.append(this.LIZIZ);
        sb.append(", isPureModeOpen=");
        sb.append(this.LIZJ);
        sb.append(", isPureEnhancedModeOpen=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C19548611Tl(String os, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(os, "os");
        this.LIZ = os;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
