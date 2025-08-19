package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816930xGy {

    @SerializedName("rtc_ext_info")
    public final String LIZ;

    @SerializedName("core_setting")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1816930xGy)) {
            return false;
        }
        C1816930xGy c1816930xGy = (C1816930xGy) obj;
        return Intrinsics.areEqual(this.LIZ, c1816930xGy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1816930xGy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    static {
        new Object() { // from class: X.0xGz
        };
    }

    public C1816930xGy() {
        this("", "");
    }

    public final boolean LIZJ() {
        String str = this.LIZ;
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomRtcExtra{rtc_ext_info=");
        sb.append(this.LIZ);
        sb.append(", core_setting=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1816930xGy(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
