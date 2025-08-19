package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619130OAa {

    @SerializedName("entry_type")
    public final int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("icon_url")
    public final String LIZJ;

    @SerializedName("jump_url")
    public final String LIZLLL;

    @SerializedName("show_disclaimer")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C619130OAa)) {
            return false;
        }
        C619130OAa c619130OAa = (C619130OAa) obj;
        return this.LIZ == c619130OAa.LIZ && Intrinsics.areEqual(this.LIZIZ, c619130OAa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c619130OAa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c619130OAa.LIZLLL) && this.LJ == c619130OAa.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionEntry(entryType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", iconURL=");
        sb.append(this.LIZJ);
        sb.append(", jumpURL=");
        sb.append(this.LIZLLL);
        sb.append(", showDisClaimer=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C619130OAa(int i, String str, String str2, String str3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z;
    }
}
