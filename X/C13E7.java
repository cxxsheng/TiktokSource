package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13E7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13E7 {

    @SerializedName("mac")
    public final String LIZ;

    @SerializedName("ssid")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13E7)) {
            return false;
        }
        C13E7 c13e7 = (C13E7) obj;
        return Intrinsics.areEqual(this.LIZ, c13e7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c13e7.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardAdWifiInfo(mac=");
        sb.append(this.LIZ);
        sb.append(", ssid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C13E7(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
