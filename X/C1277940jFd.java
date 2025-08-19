package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.legoImp.task.SysOptimizerTask;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277940jFd {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("procNames")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("delayMillis")
    public long LIZJ = 0;

    @SerializedName("enableTest")
    public boolean LIZLLL = false;

    @SerializedName("enableReport")
    public boolean LJ = false;

    @SerializedName("fields")
    public List<SysOptimizerTask.FieldInfo> LJFF = new ArrayList();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FieldSetOptParam{enable=");
        sb.append(this.LIZ);
        sb.append(", procNames=");
        sb.append(this.LIZIZ);
        sb.append(", delayMillis=");
        sb.append(this.LIZJ);
        sb.append(", enableTest=");
        sb.append(this.LIZLLL);
        sb.append(", enableReport=");
        sb.append(this.LJ);
        sb.append(", fields=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
