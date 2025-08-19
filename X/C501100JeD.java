package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501100JeD {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("switch_title")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501100JeD)) {
            return false;
        }
        C501100JeD c501100JeD = (C501100JeD) obj;
        return Intrinsics.areEqual(this.LIZ, c501100JeD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c501100JeD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c501100JeD.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogConfig(settingTitle=");
        sb.append(this.LIZ);
        sb.append(", settingDescription=");
        sb.append(this.LIZIZ);
        sb.append(", settingSwitchTitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C501100JeD() {
        this(null, null, null);
    }

    public C501100JeD(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
