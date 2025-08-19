package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ilx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259540ilx {

    @SerializedName("testTriggerProbability")
    public long LIZLLL;

    @SerializedName("testTriggerRange")
    public int LJ;

    @SerializedName("crashType")
    public String LIZ = "java";

    @SerializedName("crashStack")
    public String LIZIZ = "";

    @SerializedName("testTriggerDelay")
    public long LIZJ = -1;

    @SerializedName("crashMsg")
    public String LJFF = "PUBLISH_FUSED_TEST_EXCEPTION";

    @SerializedName("customerDataTags")
    public String LJI = "";

    @SerializedName("customerFilters")
    public String LJII = "";

    @SerializedName("logType")
    public String LJIIIIZZ = "LOG_TYPE_PUBLISH_FUSED_TEST";

    @SerializedName("appLogEvent")
    public String LJIIIZ = "publish_test_drill";

    @SerializedName("appLogWithDataTags")
    public String LJIIJ = "";

    @SerializedName("drillPath")
    public String LJIIJJI = "";

    @SerializedName("syncWithException")
    public boolean LJIIL = true;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTestSupportConfig{crashType='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", crashStack='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", testTriggerDelay=");
        sb.append(this.LIZJ);
        sb.append(", testTriggerProbability=");
        sb.append(this.LIZLLL);
        sb.append(", testTriggerRange=");
        sb.append(this.LJ);
        sb.append(", crashMsg='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", customerDataTags='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", customerFilters='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append(", logType='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append(", appLogEvent='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", drillPath='");
        sb.append(this.LJIIJJI);
        sb.append('\'');
        sb.append(", syncWithException=");
        sb.append(this.LJIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
