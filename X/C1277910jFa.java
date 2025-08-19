package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277910jFa {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("procNames")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("delayMillis")
    public long LIZJ = 8000;

    @SerializedName("enableTest")
    public boolean LIZLLL = false;

    @SerializedName("enableReport")
    public boolean LJ = false;

    @SerializedName("enableLogVerbosity")
    public boolean LJFF = false;

    @SerializedName("enableHiddenApi")
    public boolean LJI = false;

    @SerializedName("enableMessageQueue")
    public boolean LJII = false;

    @SerializedName("enablePhoneWindow")
    public boolean LJIIIIZZ = false;

    @SerializedName("enableDecorView")
    public boolean LJIIIZ = false;

    @SerializedName("enableViewGetMatrix")
    public boolean LJIIJ = false;

    @SerializedName("enableDisplayManager")
    public boolean LJIIJJI = false;

    @SerializedName("enableViewRootImpl")
    public boolean LJIIL = false;

    @SerializedName("enableActivity")
    public boolean LJIILIIL = false;

    @SerializedName("enableExit")
    public boolean LJIILJJIL = false;

    @SerializedName("enableKillProcess")
    public boolean LJIILL = false;

    @SerializedName("enableRemoveView")
    public boolean LJIILLIIL = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AHookParam{enable=");
        sb.append(this.LIZ);
        sb.append(", procNames=");
        sb.append(this.LIZIZ);
        sb.append(", delayMillis=");
        sb.append(this.LIZJ);
        sb.append(", enableTest=");
        sb.append(this.LIZLLL);
        sb.append(", enableReport=");
        sb.append(this.LJ);
        sb.append(", enableLogVerbosity=");
        sb.append(this.LJFF);
        sb.append(", enableHiddenApi=");
        sb.append(this.LJI);
        sb.append(", enableMessageQueue=");
        sb.append(this.LJII);
        sb.append(", enablePhoneWindow=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableDecorView=");
        sb.append(this.LJIIIZ);
        sb.append(", enableViewGetMatrix=");
        sb.append(this.LJIIJ);
        sb.append(", enableDisplayManager=");
        sb.append(this.LJIIJJI);
        sb.append(", enableViewRootImpl=");
        sb.append(this.LJIIL);
        sb.append(", enableActivity=");
        sb.append(this.LJIILIIL);
        sb.append(", enableExit=");
        sb.append(this.LJIILJJIL);
        sb.append(", enableKillProcess=");
        sb.append(this.LJIILL);
        sb.append(", enableRemoveView=");
        sb.append(this.LJIILLIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
