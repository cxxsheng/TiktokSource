package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;

/* renamed from: X.1Ezq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303831Ezq extends LazyDataBase {

    @SerializedName("url")
    public String LIZ = "";

    @SerializedName("btm_code")
    public String LIZIZ = "";

    public final String LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "btm_code", this, this.LIZIZ);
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

    public final String LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "url", this, this.LIZ);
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
}
