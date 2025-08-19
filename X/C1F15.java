package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;

/* renamed from: X.1F15, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F15 extends LazyDataBase {

    @SerializedName("btm")
    public String LIZ = "";

    @SerializedName("platform")
    public String LIZIZ = "native";

    @SerializedName("bst")
    public boolean LIZJ;

    @SerializedName("origin")
    public boolean LIZLLL;

    public final boolean LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "bst", this, Boolean.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZJ;
        this.LIZJ = zBooleanValue;
        return zBooleanValue;
    }

    public final String LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "btm", this, this.LIZ);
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

    public final boolean LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "origin", this, Boolean.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZLLL;
        this.LIZLLL = zBooleanValue;
        return zBooleanValue;
    }

    public final String LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "platform", this, this.LIZIZ);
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
