package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import java.security.SecureRandom;

/* renamed from: X.0irS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1262950irS {

    @SerializedName("openRate")
    public int LIZJ;

    @SerializedName("regex")
    public String LIZLLL;

    @SerializedName("open_sub_rate")
    public int LJ;

    @SerializedName("raphael_track_mmap")
    public boolean LJFF;

    @SerializedName("collect_leak")
    public boolean LJII;

    @SerializedName("collect_interval")
    public long LJIIIIZZ;

    @SerializedName("unwind_java")
    public boolean LJIIIZ;

    @SerializedName("raphael_dump_threshold")
    public int LIZ = 300;

    @SerializedName("raphael_dump_interval")
    public int LIZIZ = -1;

    @SerializedName("raphael_min_track_malloc_size")
    public int LJI = -1;

    public final boolean LIZ() {
        if (this.LIZJ <= 0) {
            return true;
        }
        int iNextInt = new SecureRandom().nextInt(this.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open_rate ");
        sb.append(this.LIZJ);
        sb.append(" randomResult ");
        sb.append(iNextInt);
        ALog.i("RaphaelTask", StringBuilderCache.release(sb));
        if (iNextInt == 0) {
            return true;
        }
        return false;
    }
}
