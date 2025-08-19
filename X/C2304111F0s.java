package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1F0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304111F0s extends LazyDataBase {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("all_btm_prefix")
    public List<String> LIZIZ = new ArrayList();

    public final List<String> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZIZ, String.class, "all_btm_prefix");
        this.LIZIZ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final boolean LIZIZ() {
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
