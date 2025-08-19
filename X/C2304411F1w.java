package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;

/* renamed from: X.1F1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304411F1w extends LazyDataBase {

    @SerializedName("bst_enable")
    public boolean LIZ;

    @SerializedName("models")
    public ArrayList<C2304371F1s> LIZIZ = new ArrayList<>();

    @SerializedName("page_control")
    public ArrayList<C2304401F1v> LIZJ = new ArrayList<>();

    @SerializedName("bst_tag")
    public String LIZLLL = "";

    public final boolean LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "bst_enable", this, Boolean.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZ;
        this.LIZ = zBooleanValue;
        return zBooleanValue;
    }

    public final ArrayList<C2304371F1s> LIZIZ() {
        ArrayList<C2304371F1s> arrayListLIZ = C2304121F0t.LIZ(this, this.LIZIZ, C2304371F1s.class, "models");
        this.LIZIZ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final ArrayList<C2304401F1v> LIZJ() {
        ArrayList<C2304401F1v> arrayListLIZ = C2304121F0t.LIZ(this, this.LIZJ, C2304401F1v.class, "page_control");
        this.LIZJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final String LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "bst_tag", this, this.LIZLLL);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZLLL;
        }
        this.LIZLLL = str;
        return str;
    }

    public final void LJFF() {
        this.LIZLLL = "v2";
        C2304121F0t.LIZJ(this, "bst_tag");
    }

    public final void LJ(boolean z) {
        this.LIZ = z;
        C2304121F0t.LIZJ(this, "bst_enable");
    }
}
