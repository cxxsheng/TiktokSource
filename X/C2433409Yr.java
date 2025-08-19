package X;

import com.bytedance.android.live.base.model.message.IImDeleteMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.ImDeleteMessage")
/* renamed from: X.09Yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2433409Yr extends BaseLiveMessage implements IImDeleteMessage {

    @SerializedName("delete_msg_ids")
    public List<Long> a;

    @Override // com.bytedance.android.live.base.model.message.IImDeleteMessage
    public final List<Long> getDeleteMsgIds() {
        return this.a;
    }

    public C2433409Yr() {
        this.type = MessageType.IM_DELETE;
    }
}
