package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.CNYATaskMessage")
/* renamed from: X.09gD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475409gD extends BaseLiveMessage {

    @SerializedName("watch_duration")
    public int a;

    @SerializedName("watch_total")
    public int b;

    @SerializedName("all_desc")
    public Map<String, String> c;

    @SerializedName("all_image")
    public Map<String, ImageModel> d;

    @SerializedName("current_round")
    public int e;

    @SerializedName("pct")
    public int f;

    @SerializedName("round_target")
    public List<Long> g;

    public C2475409gD() {
        setType(MessageType.CNY_A_TASK_MESSAGE);
    }
}
