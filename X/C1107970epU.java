package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107970epU {

    @SerializedName("panel_enable")
    public Boolean LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("task_expire_time")
    public String LIZJ;

    @SerializedName("button_info")
    public C1107980epV LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJ;
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107970epU)) {
            return false;
        }
        C1107970epU c1107970epU = (C1107970epU) obj;
        return Intrinsics.areEqual(this.LIZ, c1107970epU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1107970epU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1107970epU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1107970epU.LIZLLL) && Intrinsics.areEqual(this.LJ, c1107970epU.LJ) && Intrinsics.areEqual(this.LJFF, c1107970epU.LJFF);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1107980epV c1107980epV = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1107980epV == null ? 0 : c1107980epV.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendDiggPanel(panelEnabled=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", taskExpireTime=");
        sb.append(this.LIZJ);
        sb.append(", buttonInfo=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", awemeId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1107980epV LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1107970epU() {
        this(Boolean.FALSE, null, null, null, null, null);
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public C1107970epU(Boolean bool, String str, String str2, C1107980epV c1107980epV, String str3, String str4) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c1107980epV;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
