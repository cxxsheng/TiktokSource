package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Htt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376581Htt {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("nonage_btn_title")
    public final String LIZJ;

    @SerializedName("adult_btn_title")
    public final String LIZLLL;

    @SerializedName("verify_failed_toast")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2376581Htt)) {
            return false;
        }
        C2376581Htt c2376581Htt = (C2376581Htt) obj;
        return Intrinsics.areEqual(this.LIZ, c2376581Htt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2376581Htt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2376581Htt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2376581Htt.LIZLLL) && Intrinsics.areEqual(this.LJ, c2376581Htt.LJ);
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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewUserAgeConfirmText(title=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", teenagerOption=");
        sb.append(this.LIZJ);
        sb.append(", adultOption=");
        sb.append(this.LIZLLL);
        sb.append(", errorMessage=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C2376581Htt() {
        this(null, null, null, null, null);
    }

    public C2376581Htt(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
