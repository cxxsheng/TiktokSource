package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Eyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303131Eyi extends LazyDataBase {

    @SerializedName("event")
    public final String LIZ = "";

    @SerializedName("chain_length")
    public int LIZIZ = -1;

    @SerializedName("default_send")
    public final int LIZJ = 1;

    @SerializedName("ignore_bcm_filter")
    public final int LIZLLL;

    @SerializedName("btm_allowlist")
    public final List<String> LJ;

    @SerializedName("btm_blocklist")
    public final List<String> LJFF;

    public final List<String> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJ, String.class, "btm_allowlist");
        this.LJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final List<String> LIZIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJFF, String.class, "btm_blocklist");
        this.LJFF = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "chain_length", this, Integer.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZIZ;
        this.LIZIZ = iIntValue;
        return iIntValue;
    }

    public final int LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "default_send", this, Integer.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZJ;
        this.LIZJ = iIntValue;
        return iIntValue;
    }

    public final String LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "event", this, this.LIZ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZ;
        }
        this.LIZ = str;
        return str;
    }

    public final int LJFF() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "ignore_bcm_filter", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final void LJI(int i) {
        this.LIZIZ = i;
        C2304121F0t.LIZJ(this, "chain_length");
    }
}
