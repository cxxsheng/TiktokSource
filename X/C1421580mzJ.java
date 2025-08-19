package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421580mzJ {

    @SerializedName("lottie")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("left_button_text")
    public final String LIZLLL;

    @SerializedName("right_button_text")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1421580mzJ)) {
            return false;
        }
        C1421580mzJ c1421580mzJ = (C1421580mzJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1421580mzJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1421580mzJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1421580mzJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1421580mzJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1421580mzJ.LJ);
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
        sb.append("LuckyBagPopupInfo(lottie=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", leftButtonText=");
        sb.append(this.LIZLLL);
        sb.append(", rightButtonText=");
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

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1421580mzJ() {
        this(null, null, null, null, null);
    }

    public C1421580mzJ(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
