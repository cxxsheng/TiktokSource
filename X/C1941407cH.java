package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ProjectDTaskInfo")
/* renamed from: X.07cH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1941407cH extends BaseLiveMessage {

    @SerializedName("award_url")
    public String a = "https://s3.bytecdn.cn/ies/venus/webcast_activity/douyin/task_gift/package/index.html?web_bg_color=%2300FFFFFF&type=2";

    @SerializedName("left_task_count")
    public long b;

    @SerializedName("fallback_context")
    public String c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("task_begin")
    @IgnoreProtoDecode
    public boolean e;

    public C1941407cH() {
        this.type = MessageType.DOUYIN_OFFICIAL_TASK_INFO;
    }
}
