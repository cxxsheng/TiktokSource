package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Ezo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303811Ezo extends LazyDataBase {

    @SerializedName("switch")
    public final boolean LIZ;

    @SerializedName("remove_search_token_c")
    public final boolean LIZIZ;

    @SerializedName("url_allow_list")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("source_to_virtual_node")
    public final List<C2303821Ezp> LIZLLL = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("virtual_node_change_pre_list")
    public final List<C2303831Ezq> LJ = CollectionsKt__CollectionsKt.emptyList();

    public final boolean LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "remove_search_token_c", this, Boolean.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZIZ;
        this.LIZIZ = zBooleanValue;
        return zBooleanValue;
    }

    public final List<C2303821Ezp> LIZIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZLLL, C2303821Ezp.class, "source_to_virtual_node");
        this.LIZLLL = arrayListLIZ;
        return arrayListLIZ;
    }

    public final boolean LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "switch", this, Boolean.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZ;
        this.LIZ = zBooleanValue;
        return zBooleanValue;
    }

    public final List<String> LIZLLL() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZJ, String.class, "url_allow_list");
        this.LIZJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final List<C2303831Ezq> LJ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJ, C2303831Ezq.class, "virtual_node_change_pre_list");
        this.LJ = arrayListLIZ;
        return arrayListLIZ;
    }
}
