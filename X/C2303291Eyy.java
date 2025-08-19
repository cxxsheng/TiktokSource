package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Eyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303291Eyy extends LazyDataBase {

    @SerializedName("key")
    public final String LIZ = "";

    @SerializedName("values")
    public final List<Object> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public final String LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "key", this, this.LIZ);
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

    public final List<Object> LIZIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZIZ, Object.class, "values");
        this.LIZIZ = arrayListLIZ;
        return arrayListLIZ;
    }
}
