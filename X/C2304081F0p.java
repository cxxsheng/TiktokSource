package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1F0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304081F0p extends LazyDataBase {

    @SerializedName("level")
    public final int LIZ;

    @SerializedName("param")
    public final String LIZIZ = "";

    @SerializedName("value")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    public final int LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "level", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final String LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "param", this, this.LIZIZ);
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

    public final List<String> LIZJ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZJ, String.class, "value");
        this.LIZJ = arrayListLIZ;
        return arrayListLIZ;
    }
}
