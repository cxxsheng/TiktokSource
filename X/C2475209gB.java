package X;

import com.bytedance.android.live.base.model.message.IAIAutoReplyMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.AIAutoReplyMessage")
/* renamed from: X.09gB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475209gB extends BaseLiveMessage implements IAIAutoReplyMessage {

    @SerializedName("reply_msg_id")
    public long a;

    @SerializedName("reply_content")
    public String b;

    @SerializedName("schema")
    public String c;

    @SerializedName("public_area_common")
    public PublicAreaCommon d;

    @SerializedName("tag")
    public Map<String, String> e;

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IAIAutoReplyMessage
    public final String getReplyContent() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IAIAutoReplyMessage
    public final String getSchema() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IAIAutoReplyMessage
    public final Map<String, String> getTag() {
        return this.e;
    }

    public C2475209gB() {
        this.type = MessageType.AI_REPLY;
    }

    @Override // com.bytedance.android.live.base.model.message.IAIAutoReplyMessage
    public final Long getReplyId() {
        return Long.valueOf(this.a);
    }

    @Override // com.bytedance.android.live.base.model.message.IAIAutoReplyMessage
    public final IText getDisplayText() {
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null) {
            return commonMessageData.getDisplayText();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.d == null) {
            this.d = new PublicAreaCommon();
        }
        return this.d;
    }
}
