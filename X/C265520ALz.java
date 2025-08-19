package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkmicAudienceEnterMessageExtra.UserInfo")
/* renamed from: X.0ALz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C265520ALz {

    @SerializedName("user_id")
    public long LIZ;

    @SerializedName("fan_ticket")
    public long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo{userId=");
        sb.append(this.LIZ);
        sb.append(", fanTicket=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
