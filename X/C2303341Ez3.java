package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;

/* renamed from: X.1Ez3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303341Ez3 extends LazyDataBase {

    @SerializedName("sdk_switch")
    public int LIZ = 1;

    @SerializedName("bcm_sdk_switch")
    public int LIZIZ = 1;

    @SerializedName("feature")
    public final C2303251Eyu LIZJ = new C2303251Eyu();

    @SerializedName("bugfix")
    public final C2303851Ezs LIZLLL = new C2303851Ezs();

    @SerializedName("optimize")
    public final C2303861Ezt LJ = new C2303861Ezt();

    public final int LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "bcm_sdk_switch", this, Integer.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZIZ;
        this.LIZIZ = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "sdk_switch", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final void LJFF() {
        this.LIZ = 0;
        C2304121F0t.LIZJ(this, "sdk_switch");
    }

    public final C2303851Ezs LIZIZ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LIZLLL, "bugfix");
        return this.LIZLLL;
    }

    public final C2303251Eyu LIZJ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LIZJ, "feature");
        return this.LIZJ;
    }

    public final C2303861Ezt LIZLLL() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJ, "optimize");
        return this.LJ;
    }
}
