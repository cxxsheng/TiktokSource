package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0AlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276310AlW {

    @SerializedName("user_id")
    public long LIZ;

    @SerializedName("room_id")
    public long LIZIZ;

    @SerializedName("live_status")
    public int LIZJ;

    @SerializedName("filter_reason")
    public String LIZLLL = "";

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStatus{userId=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", liveStatus=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
