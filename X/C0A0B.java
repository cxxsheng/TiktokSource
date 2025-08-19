package X;

import com.bytedance.android.live.base.model.message.HotWord;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.NewHotGatherMessage")
/* renamed from: X.0A0B, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0B extends BaseLiveMessage {

    @SerializedName("hot_word_list")
    public List<HotWord> a;

    @SerializedName("switch_duration")
    public long b;

    @SerializedName("highlight_area_priority_config")
    public C2430809Xr c;

    public C0A0B() {
        this.type = MessageType.NEW_HOT_MSG_MESSAGE;
    }
}
