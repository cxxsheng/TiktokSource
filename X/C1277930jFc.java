package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.FindCatchBlockOpt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0jFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277930jFc {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("procNames")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("delayMillis")
    public long LIZJ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("enableTest")
    public boolean LIZLLL = false;

    @SerializedName("enableReport")
    public boolean LJ = false;

    @SerializedName("enableLogVerbosity")
    public boolean LJFF = false;

    @SerializedName("enableHiddenApi")
    public boolean LJI = false;

    @SerializedName("dumpArtMethodFindCatchBlockSuccess")
    public boolean LJII = false;

    @SerializedName("exceptions")
    public FindCatchBlockOpt.CatchException[] LJIIIIZZ = new FindCatchBlockOpt.CatchException[0];

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JavaExtinguisherParam{enable=");
        sb.append(this.LIZ);
        sb.append(", procNames=");
        sb.append(this.LIZIZ);
        sb.append(", delayMillis=");
        sb.append(this.LIZJ);
        sb.append(", enableTest=");
        sb.append(this.LIZLLL);
        sb.append(", enableLogVerbosity=");
        sb.append(this.LJFF);
        sb.append(", enableHiddenApi=");
        sb.append(this.LJI);
        sb.append(", dumpArtMethodFindCatchBlockSuccess=");
        sb.append(this.LJII);
        sb.append(", exceptions=");
        sb.append(Arrays.toString(this.LJIIIIZZ));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
