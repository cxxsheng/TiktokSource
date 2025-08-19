package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1F14, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F14 extends LazyDataBase {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("monitor_event")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("max_diff_count")
    public int LIZJ = 2;

    @SerializedName("record_alog_time")
    public int LIZLLL = 300;

    @SerializedName("loop_time")
    public long LJ = 300;

    @SerializedName("all_monitor_page")
    public List<String> LJFF = new ArrayList();

    public final List<String> LIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJFF, String.class, "all_monitor_page");
        this.LJFF = arrayListLIZ;
        return arrayListLIZ;
    }

    public final List<String> LIZIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LIZIZ, String.class, "monitor_event");
        this.LIZIZ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final long LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "loop_time", this, Long.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LJ;
        this.LJ = jLongValue;
        return jLongValue;
    }

    public final int LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "max_diff_count", this, Integer.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZJ;
        this.LIZJ = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "record_alog_time", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final boolean LJFF() {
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
