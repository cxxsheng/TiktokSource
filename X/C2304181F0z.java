package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1F0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304181F0z extends LazyDataBase {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("backup_event")
    public String LIZIZ = "";

    @SerializedName("all_backup_page")
    public List<String> LIZJ = new ArrayList();

    public final List<String> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZJ, String.class, "all_backup_page");
        this.LIZJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final String LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "backup_event", this, this.LIZIZ);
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

    public final boolean LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "enable", this, Boolean.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZ;
        this.LIZ = zBooleanValue;
        return zBooleanValue;
    }
}
