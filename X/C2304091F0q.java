package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1F0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304091F0q extends LazyDataBase {

    @SerializedName("sdk_error")
    public final int LIZ;

    @SerializedName("rating")
    public final List<C2304081F0p> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("report_to_quality_platform")
    public final int LIZJ;

    @SerializedName("upload_alog")
    public final int LIZLLL;

    public final List<C2304081F0p> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZIZ, C2304081F0p.class, "rating");
        this.LIZIZ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "report_to_quality_platform", this, Integer.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZJ;
        this.LIZJ = iIntValue;
        return iIntValue;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "upload_alog", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }
}
