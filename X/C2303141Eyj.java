package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Eyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303141Eyj extends LazyDataBase {

    @SerializedName("switch")
    public int LIZIZ;

    @SerializedName("use_gecko")
    public int LIZ = 1;

    @SerializedName("delete_unregistered")
    public int LIZJ = 1;

    @SerializedName("biz_whitelist")
    public List<String> LIZLLL = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("key_whitelist")
    public List<String> LJ = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZLLL, String.class, "biz_whitelist");
        this.LIZLLL = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "delete_unregistered", this, Integer.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZJ;
        this.LIZJ = iIntValue;
        return iIntValue;
    }

    public final List<String> LIZJ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJ, String.class, "key_whitelist");
        this.LJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "switch", this, Integer.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZIZ;
        this.LIZIZ = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "use_gecko", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }
}
