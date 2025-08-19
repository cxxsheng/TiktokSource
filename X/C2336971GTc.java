package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1GTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2336971GTc {

    @SerializedName("enableTouchDetector")
    public boolean LIZ;

    @SerializedName("sample")
    public int LIZIZ;

    @SerializedName("maxMoveRecordCount")
    public int LIZJ = 10;

    @SerializedName("minCalcRecordCount")
    public int LIZLLL = 10;

    @SerializedName("coef")
    public int LJ = 2;

    @SerializedName("minMoveInterval")
    public int LJFF = 250;

    @SerializedName("enableSnapshotDetector")
    public boolean LJI = true;

    @SerializedName("minSnapshotInterval")
    public int LJII = 300;

    @SerializedName("moveEventDelayTime")
    public long LJIIIIZZ = 100;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreezeScreenDetectorConfig{enableTouchDetector=");
        sb.append(this.LIZ);
        sb.append(", maxMoveRecordCount=");
        sb.append(this.LIZJ);
        sb.append(", minCalcRecordCount=");
        sb.append(this.LIZLLL);
        sb.append(", coef=");
        sb.append(this.LJ);
        sb.append(", minMoveInterval=");
        sb.append(this.LJFF);
        sb.append(", enableSnapshotDetector=");
        sb.append(this.LJI);
        sb.append(", minSnapshotInterval=");
        sb.append(this.LJII);
        sb.append(", moveEventDelayTime=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
