package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605060NhV {

    @SerializedName("open_url")
    public final String LIZ;

    @SerializedName("toast_text")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C605060NhV)) {
            return false;
        }
        C605060NhV c605060NhV = (C605060NhV) obj;
        return Intrinsics.areEqual(this.LIZ, c605060NhV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c605060NhV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c605060NhV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c605060NhV.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductAppointInfoDTO(openUrl=");
        sb.append(this.LIZ);
        sb.append(", toastText=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C605060NhV() {
        this(null, null, null, null);
    }

    public C605060NhV(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
