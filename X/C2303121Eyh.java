package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Eyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303121Eyh extends LazyDataBase {

    @SerializedName("btm_page_show_switch")
    public final int LIZ;

    @SerializedName("btm_page_show_default_send")
    public final int LIZLLL;

    @SerializedName("logger_type")
    public final int LJII;

    @SerializedName("btm_page_show_allowlist")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("btm_page_show_blocklist")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("event_default_allowlist")
    public final List<String> LJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("event_default_blocklist")
    public final List<String> LJFF = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("chain_length")
    public final int LJI = 20;

    @SerializedName("event_config")
    public final List<C2303131Eyi> LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZIZ, String.class, "btm_page_show_allowlist");
        this.LIZIZ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final List<String> LIZIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZJ, String.class, "btm_page_show_blocklist");
        this.LIZJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "btm_page_show_switch", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final int LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "chain_length", this, Integer.valueOf(this.LJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJI;
        this.LJI = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "btm_page_show_default_send", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final List<C2303131Eyi> LJFF() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJIIIIZZ, C2303131Eyi.class, "event_config");
        this.LJIIIIZZ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final List<String> LJI() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJ, String.class, "event_default_allowlist");
        this.LJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final List<String> LJII() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJFF, String.class, "event_default_blocklist");
        this.LJFF = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LJIIIIZZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "logger_type", this, Integer.valueOf(this.LJII));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJII;
        this.LJII = iIntValue;
        return iIntValue;
    }
}
