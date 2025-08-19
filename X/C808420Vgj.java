package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808420Vgj {

    @SerializedName("bar_icon")
    public C01YJ LIZ;

    @SerializedName("bar_title")
    public String LIZIZ;

    @SerializedName("bar_text")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("text")
    public String LJ;

    @SerializedName("agreement")
    public C01YK[] LJFF;

    @SerializedName("vcd_user_info")
    public C808270VgU LJI;
    public String LJII;
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808420Vgj)) {
            return false;
        }
        C808420Vgj c808420Vgj = (C808420Vgj) obj;
        return Intrinsics.areEqual(this.LIZ, c808420Vgj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c808420Vgj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c808420Vgj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c808420Vgj.LIZLLL) && Intrinsics.areEqual(this.LJ, c808420Vgj.LJ) && Intrinsics.areEqual(this.LJFF, c808420Vgj.LJFF) && Intrinsics.areEqual(this.LJI, c808420Vgj.LJI) && Intrinsics.areEqual(this.LJII, c808420Vgj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c808420Vgj.LJIIIIZZ);
    }

    public final int hashCode() {
        C01YJ c01yj = this.LIZ;
        int iHashCode = (((((((((c01yj == null ? 0 : c01yj.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        C01YK[] c01ykArr = this.LJFF;
        int iHashCode2 = (iHashCode + (c01ykArr == null ? 0 : Arrays.hashCode(c01ykArr))) * 31;
        C808270VgU c808270VgU = this.LJI;
        int iHashCode3 = (iHashCode2 + (c808270VgU == null ? 0 : c808270VgU.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdPopupStruct(barIcon=");
        sb.append(this.LIZ);
        sb.append(", barTitle=");
        sb.append(this.LIZIZ);
        sb.append(", barText=");
        sb.append(this.LIZJ);
        sb.append(", dialogTitle=");
        sb.append(this.LIZLLL);
        sb.append(", dialogText=");
        sb.append(this.LJ);
        sb.append(", agreementText=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(", vcdUserInfo=");
        sb.append(this.LJI);
        sb.append(", dialogShowFrom=");
        sb.append(this.LJII);
        sb.append(", dialogShowFromValue=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01YK[] LIZ() {
        return this.LJFF;
    }

    public final C01YJ LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public C808420Vgj() {
        this(null, "", "", "", "", null, null, null, null);
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public C808420Vgj(C01YJ c01yj, String barTitle, String barText, String dialogTitle, String dialogText, C01YK[] c01ykArr, C808270VgU c808270VgU, String str, String str2) {
        Intrinsics.checkNotNullParameter(barTitle, "barTitle");
        Intrinsics.checkNotNullParameter(barText, "barText");
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogText, "dialogText");
        this.LIZ = c01yj;
        this.LIZIZ = barTitle;
        this.LIZJ = barText;
        this.LIZLLL = dialogTitle;
        this.LJ = dialogText;
        this.LJFF = c01ykArr;
        this.LJI = c808270VgU;
        this.LJII = str;
        this.LJIIIIZZ = str2;
    }
}
