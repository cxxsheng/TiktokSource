package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109150erO {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZIZ;

    @SerializedName("cancel_text")
    public String LIZJ;

    @SerializedName("confirm_text")
    public String LIZLLL;

    @SerializedName("alert_show_interval_days")
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109150erO)) {
            return false;
        }
        C1109150erO c1109150erO = (C1109150erO) obj;
        return Intrinsics.areEqual(this.LIZ, c1109150erO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1109150erO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1109150erO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1109150erO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1109150erO.LJ);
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
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestSelectionDialogConfig(title=");
        sb.append(this.LIZ);
        sb.append(", description=");
        sb.append(this.LIZIZ);
        sb.append(", cancelText=");
        sb.append(this.LIZJ);
        sb.append(", confirmText=");
        sb.append(this.LIZLLL);
        sb.append(", days=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1109150erO() {
        this(null, null, null, null, 0);
    }

    public C1109150erO(String str, String str2, String str3, String str4, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
    }
}
