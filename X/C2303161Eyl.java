package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;

/* renamed from: X.1Eyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303161Eyl extends LazyDataBase {

    @SerializedName("switch")
    public final int LIZ = 1;

    @SerializedName("use_gecko")
    public final int LIZIZ;

    public final int LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "switch", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "use_gecko", this, Integer.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZIZ;
        this.LIZIZ = iIntValue;
        return iIntValue;
    }
}
