package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967050bAC {

    @SerializedName("new_user_pop_at")
    public final int LIZ;

    @SerializedName("frequency_daily_ctrl")
    public final int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("left_btn_text")
    public final String LIZLLL;

    @SerializedName("right_btn_text")
    public final String LJ;

    @SerializedName("value_points")
    public final List<C967040bAB> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967050bAC)) {
            return false;
        }
        C967050bAC c967050bAC = (C967050bAC) obj;
        return this.LIZ == c967050bAC.LIZ && this.LIZIZ == c967050bAC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c967050bAC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c967050bAC.LIZLLL) && Intrinsics.areEqual(this.LJ, c967050bAC.LJ) && Intrinsics.areEqual(this.LJFF, c967050bAC.LJFF);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C967040bAB> list = this.LJFF;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ElderModeDialogConfig(newUserFrequency=");
        sb.append(this.LIZ);
        sb.append(", dailyFrequency=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", enterButtonText=");
        sb.append(this.LIZLLL);
        sb.append(", exitButtonText=");
        sb.append(this.LJ);
        sb.append(", innerConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final List<C967040bAB> LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C967050bAC() {
        this(0, 0, null, null, null, null);
    }

    public final boolean LJI() {
        List<C967040bAB> list = this.LJFF;
        if (list != null) {
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                return ((C967040bAB) it.next()).LIZJ();
            }
            return false;
        }
        return false;
    }

    public C967050bAC(int i, int i2, String str, String str2, String str3, List<C967040bAB> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = list;
    }
}
