package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.UserRoom")
/* renamed from: X.09Z0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09Z0 {

    @SerializedName("type")
    public long LIZ;

    @SerializedName("room")
    public String LIZIZ;

    @SerializedName("user")
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserRoom{type=");
        sb.append(this.LIZ);
        sb.append(", room='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", user='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
