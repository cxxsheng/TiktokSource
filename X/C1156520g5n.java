package X;

import com.bytedance.forest.model.ResourceConfig;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0g5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156520g5n {

    @SerializedName("res_list")
    public List<C1156530g5o> LIZIZ;

    @SerializedName("res_type")
    public String LIZ = "";
    public final transient ArrayList<ResourceConfig> LIZJ = new ArrayList<>();

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<ResourceConfig> LIZ() {
        List listFilterNotNull;
        List<C1156530g5o> list = this.LIZIZ;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                this.LIZJ.add(((C1156530g5o) it.next()).LIZ());
            }
        }
        return this.LIZJ;
    }
}
