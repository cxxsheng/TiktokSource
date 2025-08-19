package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0pd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523110pd4 {

    @SerializedName("enablePluginErrorFallback")
    public int LIZ;

    @SerializedName("enablePluginVersionCheck")
    public int LIZIZ;

    @SerializedName("enableHostInit")
    public int LIZLLL;

    @SerializedName("enableNewDiMode")
    public int LJ;

    @SerializedName("enablePluginForceEnsure")
    public int LJFF;

    @SerializedName("disableOptimizeSwitchAccountProcess")
    public int LJII;

    @SerializedName("enableCJWebScanHandler")
    public int LJIIIIZZ;

    @SerializedName("blockPluginVersions")
    public String LIZJ = "";

    @SerializedName("collectLogType")
    public String LJI = "";

    @SerializedName("cjWebScanWhiteList")
    public List<String> LJIIIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("cjWebScanBlackList")
    public List<String> LJIIJ = CollectionsKt__CollectionsKt.emptyList();

    public final String LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LJIIJ;
    }

    public final List<String> LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final int LJIIIZ() {
        return this.LIZ;
    }

    public final int LJIIJ() {
        return this.LJFF;
    }

    public final int LJIIJJI() {
        return this.LIZIZ;
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePluginErrorFallback_");
        sb.append(this.LIZ);
        sb.append("_enablePluginVersionCheck_");
        sb.append(this.LIZIZ);
        sb.append("_blockPluginVersions_");
        sb.append(this.LIZJ);
        sb.append("_enableHostInit_");
        sb.append(this.LIZLLL);
        sb.append("_enableNewDiMode_");
        sb.append(this.LJ);
        sb.append("_enablePluginForceEnsure_");
        sb.append(this.LJFF);
        sb.append("_collectLogType_");
        sb.append(this.LJI);
        sb.append("_disableOptimizeSwitchAccountProcess_");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }
}
