package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Eyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303261Eyv extends LazyDataBase {

    @SerializedName("switch")
    public final int LIZ;

    @SerializedName("event_config")
    public final List<C2303281Eyx> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public final List<C2303281Eyx> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZIZ, C2303281Eyx.class, "event_config");
        this.LIZIZ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "switch", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }
}
