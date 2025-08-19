package X;

import com.bytedance.android.live.base.model.message.IExhibitionChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ExhibitionChatMessage")
/* renamed from: X.09hL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2482409hL extends BaseLiveMessage implements IExhibitionChatMessage {

    @SerializedName("display_text")
    public Text a;

    @SerializedName("public_area_common")
    public PublicAreaCommon b;

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        return true;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return null;
    }

    public C2482409hL() {
        this.type = MessageType.EXHIBITION_CHAT;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.b == null) {
            this.b = new PublicAreaCommon();
        }
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }
}
