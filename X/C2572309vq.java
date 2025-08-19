package X;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.multianchor.model.BizExtra;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.api.linkmic.ListResponse.ResponseData")
/* renamed from: X.09vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2572309vq {

    @SerializedName("user")
    public List<AnchorLinkUser> LIZ;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public BizExtra LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorLinkUserList{mLinkUsers=");
        sb.append(this.LIZ);
        sb.append(", linkerContentMap=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
