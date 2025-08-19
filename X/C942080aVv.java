package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0aVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942080aVv {
    public static final /* synthetic */ int LJIIJ = 0;

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("speed")
    public int LIZIZ = 52;

    @SerializedName("age_level")
    public int LIZJ = 2;

    @SerializedName("age_level_list")
    public List<Integer> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(0, 1, 2);

    @SerializedName("device_score")
    public float LJ = 8.8f;

    @SerializedName("from_device_score")
    public float LJFF = 8.8f;

    @SerializedName("to_device_score")
    public float LJI = 9999.0f;

    @SerializedName("support_entrance")
    public List<String> LJII = CollectionsKt__CollectionsKt.mutableListOf("homepage_hot", "homepage_follow", "homepage_tablive");

    @SerializedName("max_long_press_guide_count")
    public int LJIIIIZZ = 1;

    @SerializedName("danmaku_timeout_time")
    public long LJIIIZ = 1000;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LJIIIZ;
    }

    public final float LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final float LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJIIIIZZ() {
        return this.LJII;
    }

    public final float LJIIIZ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePreviewDanmakuConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", speed=");
        sb.append(this.LIZIZ);
        sb.append(", ageLevel=");
        sb.append(this.LIZJ);
        sb.append(", ageLevelList=");
        sb.append(this.LIZLLL);
        sb.append(", deviceScore=");
        sb.append(this.LJ);
        sb.append(", fromDeviceScore=");
        sb.append(this.LJFF);
        sb.append(", toDeviceScore=");
        sb.append(this.LJI);
        sb.append(", supportEntrance=");
        sb.append(this.LJII);
        sb.append(", maxLongPressGuideCount=");
        sb.append(this.LJIIIIZZ);
        sb.append(", danmakuTimeoutTime=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
