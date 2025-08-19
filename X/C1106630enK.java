package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0enK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106630enK {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("award_amount")
    public final String LIZIZ;

    @SerializedName("award_unit")
    public final String LIZJ;

    @SerializedName("tips")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1106630enK)) {
            return false;
        }
        C1106630enK c1106630enK = (C1106630enK) obj;
        return Intrinsics.areEqual(this.LIZ, c1106630enK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1106630enK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1106630enK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1106630enK.LIZLLL);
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
        sb.append("CoinBubbleToastData(title=");
        sb.append(this.LIZ);
        sb.append(", awardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", awardUnit=");
        sb.append(this.LIZJ);
        sb.append(", tips=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1106630enK() {
        this(null, null, null, null);
    }

    public C1106630enK(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
