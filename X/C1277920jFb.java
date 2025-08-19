package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.crash.proxyinstance.TryProxy;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277920jFb {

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

    @SerializedName("enablePhoneWindow")
    public boolean LJII = false;

    @SerializedName("enableDecorView")
    public boolean LJIIIIZZ = false;

    @SerializedName("enableJSONObject")
    public boolean LJIIIZ = false;

    @SerializedName("enableHandler")
    public boolean LJIIJ = false;

    @SerializedName("transparentTransmission")
    public boolean LJIIJJI = true;

    @SerializedName("enableLog")
    public boolean LJIIL = false;

    @SerializedName("monitorRunnable")
    public List<String> LJIILIIL = new ArrayList();

    @SerializedName("removeRunnable")
    public List<String> LJIILJJIL = new ArrayList();

    @SerializedName("switchToMainThreadRunnable")
    public List<String> LJIILL = new ArrayList();

    @SerializedName("enableDexMaker")
    public boolean LJIILLIIL = false;

    @SerializedName("proxyMethods")
    public List<TryProxy.ProxyMethod> LJIIZILJ = new ArrayList();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyInstanceParam{enable=");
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
        sb.append(", enablePhoneWindow=");
        sb.append(this.LJII);
        sb.append(", enableDecorView=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableJSONObject=");
        sb.append(this.LJIIIZ);
        sb.append(", enableHandler=");
        sb.append(this.LJIIJ);
        sb.append(", transparentTransmission=");
        sb.append(this.LJIIJJI);
        sb.append(", enableLog=");
        sb.append(this.LJIIL);
        sb.append(", monitorRunnable=");
        sb.append(this.LJIILIIL);
        sb.append(", removeRunnable=");
        sb.append(this.LJIILJJIL);
        sb.append(", switchToMainThreadRunnable=");
        sb.append(this.LJIILL);
        sb.append(", enableDexMaker=");
        sb.append(this.LJIILLIIL);
        sb.append(", proxyMethods=");
        sb.append(this.LJIIZILJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
