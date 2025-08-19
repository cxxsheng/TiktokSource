package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0CJ8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJ8 {

    @SerializedName("LinearVolume")
    public int LIZ;

    @SerializedName("RoomId")
    public String LIZIZ;

    @SerializedName("UserId")
    public String LIZJ;

    @SerializedName("StreamType")
    public int LIZLLL;

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VolumeInfo(linearVolume=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", rtcUserId=");
        sb.append(this.LIZJ);
        sb.append(", streamType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
