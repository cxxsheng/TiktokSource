package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.04a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1163204a3 {

    @SerializedName("open_user_id")
    public String LIZ;

    @SerializedName("room_id")
    public long LIZIZ;

    @SerializedName("live_status")
    public int LIZJ;

    @SerializedName("room_id_str")
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserLiveStatusModel{openUserId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", liveStatus=");
        sb.append(this.LIZJ);
        sb.append(", room_id_str='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }
}
