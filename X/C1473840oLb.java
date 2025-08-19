package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.open.api.GetMineUnencryptedInfoResponse.Data.UserUnencryptedInfo")
/* renamed from: X.0oLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1473840oLb {

    @SerializedName("open_id")
    public String LIZ = "";

    @SerializedName("nick_name")
    public String LIZIZ = "";

    @SerializedName("avatar_url")
    public String LIZJ = "";

    @SerializedName("role")
    public String LIZLLL = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open id: ");
        sb.append(this.LIZ);
        sb.append(", name: ");
        sb.append(this.LIZIZ);
        sb.append(", avatar: ");
        sb.append(this.LIZJ);
        sb.append(", role: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }
}
