package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0CJ7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJ7 {

    @SerializedName("VideoPublish")
    public int LIZ;

    @SerializedName("AudioPublish")
    public int LIZIZ;

    @SerializedName("VideoCapture")
    public int LIZJ;

    @SerializedName("AudioCapture")
    public int LIZLLL;

    @SerializedName("RoomId")
    public String LJ;

    @SerializedName("UserId")
    public String LJFF;

    @SerializedName("StreamType")
    public int LJI;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatsInfos(videoPublish=");
        sb.append(this.LIZ);
        sb.append(", audioPublish=");
        sb.append(this.LIZIZ);
        sb.append(", videoCapture=");
        sb.append(this.LIZJ);
        sb.append(", audioCapture=");
        sb.append(this.LIZLLL);
        sb.append(", roomId=");
        sb.append(this.LJ);
        sb.append(", rtcUserId=");
        sb.append(this.LJFF);
        sb.append(", streamType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
