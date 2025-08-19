package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679500thJ {

    @SerializedName("device_name")
    public String LIZ;

    @SerializedName("device_type")
    public Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1679500thJ)) {
            return false;
        }
        C1679500thJ c1679500thJ = (C1679500thJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1679500thJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1679500thJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1679500thJ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiDeviceItemInfo(deviceName=");
        sb.append(this.LIZ);
        sb.append(", deviceType=");
        sb.append(this.LIZIZ);
        sb.append(", deviceExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C1679500thJ() {
        this(null, null, null);
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public C1679500thJ(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
