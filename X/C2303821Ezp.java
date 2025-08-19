package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;

/* renamed from: X.1Ezp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303821Ezp extends LazyDataBase {

    @SerializedName("source")
    public String LIZ = "";

    @SerializedName("virtual_node")
    public String LIZIZ = "";

    public final String LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "source", this, this.LIZ);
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
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "virtual_node", this, this.LIZIZ);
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
}
