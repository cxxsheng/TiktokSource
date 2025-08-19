package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.JavaFrameInfoOpt;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* renamed from: X.0jG3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1278200jG3 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enableThis")
    public boolean LIZJ;

    @SerializedName("enableInterpret")
    public boolean LIZLLL;

    @SerializedName("enableQuick")
    public boolean LJ;

    @SerializedName("enableCrash")
    public boolean LJFF;

    @SerializedName("exceptions")
    public JavaFrameInfoOpt.ExceptionInfo[] LIZIZ = new JavaFrameInfoOpt.ExceptionInfo[0];

    @SerializedName("visitMethodCount")
    public int LJI = 4;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JavaFrameMonitorParam{enable=");
        sb.append(this.LIZ);
        sb.append(", exceptions=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", enableThis=");
        sb.append(this.LIZJ);
        sb.append(", enableInterpret=");
        sb.append(this.LIZLLL);
        sb.append(", enableQuick=");
        sb.append(this.LJ);
        sb.append(", enableCrash=");
        sb.append(this.LJFF);
        sb.append(", visitMethodCount=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
