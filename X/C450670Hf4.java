package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Hf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450670Hf4 {

    @SerializedName("enable_permission_channel_clear")
    public boolean LIZ;

    @SerializedName("request_code_white_list")
    public List<Integer> LIZIZ = Collections.emptyList();

    @SerializedName("channel_name_white_list")
    public List<String> LIZJ = Collections.emptyList();

    @SerializedName("channel_name_show_map")
    public Map<String, String> LIZLLL = new HashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionBootChannelModel{enablePermissionChannelClear=");
        sb.append(this.LIZ);
        sb.append(", requestCodeWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(", channelNameWhiteList=");
        sb.append(this.LIZJ);
        sb.append(", channelNameShowMap=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
