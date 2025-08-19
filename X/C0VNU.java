package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNU {

    @SerializedName("verify_ticket")
    public final String LIZ;

    @SerializedName("channel_mobile")
    public final String LIZIZ;

    @SerializedName("sms_content")
    public final String LIZJ;

    @SerializedName("captcha")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LJ;

    @SerializedName("error_code")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VNU)) {
            return false;
        }
        C0VNU c0vnu = (C0VNU) obj;
        return Intrinsics.areEqual(this.LIZ, c0vnu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vnu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vnu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vnu.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vnu.LJ) && Intrinsics.areEqual(this.LJFF, c0vnu.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(verifyTicket=");
        sb.append(this.LIZ);
        sb.append(", channelMobile=");
        sb.append(this.LIZIZ);
        sb.append(", smsContent=");
        sb.append(this.LIZJ);
        sb.append(", captcha=");
        sb.append(this.LIZLLL);
        sb.append(", errorDescription=");
        sb.append(this.LJ);
        sb.append(", errorCode=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0VNU() {
        this(null, null, null, null, null, null);
    }

    public C0VNU(String str, String str2, String str3, String str4, String str5, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = num;
    }
}
