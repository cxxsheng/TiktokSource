package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;

/* renamed from: X.1F1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304381F1t extends LazyDataBase {

    @SerializedName("click")
    public String LIZ = "click_product";

    @SerializedName("exposure")
    public String LIZIZ = "show_product";

    public final String LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "click", this, this.LIZ);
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

    public final String LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "exposure", this, this.LIZIZ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZIZ;
        }
        this.LIZIZ = str;
        return str;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
        C2304121F0t.LIZJ(this, "click");
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
        C2304121F0t.LIZJ(this, "exposure");
    }
}
