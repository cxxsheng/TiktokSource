package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.RecommendUsersMessage")
/* renamed from: X.09iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2488309iI extends BaseLiveMessage {

    @SerializedName("alive_scene")
    public String a;

    @SerializedName("alive_ids")
    public String b;

    @SerializedName("list_title")
    public String c;

    @SerializedName("img_vertical")
    public ImageModel d;

    @SerializedName("img_horizontal")
    public ImageModel e;

    @SerializedName("display_time")
    public long f;

    @SerializedName("check_alive")
    public boolean g;

    @SerializedName("users")
    public List<C07PZ> h;

    @SerializedName("max_push_delay_time")
    public long i;

    public C2488309iI() {
        this.type = MessageType.RECOMMEND_USER_MESSAGE;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserMessage{listTitle='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", imageModel=");
        sb.append(this.d);
        sb.append(", horizontalImage=");
        sb.append(this.e);
        sb.append(", displayTime=");
        sb.append(this.f);
        sb.append(", isCheckAlive=");
        sb.append(this.g);
        sb.append(", users=");
        sb.append(this.h);
        sb.append(", maxPushDelayTime=");
        sb.append(this.i);
        sb.append(", isLocalInsertMsg=");
        sb.append(this.isLocalInsertMsg);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", localTimestamp=");
        sb.append(this.localTimestamp);
        sb.append(", baseMessage=");
        sb.append(getBaseMessage());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
