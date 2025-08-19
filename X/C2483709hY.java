package X;

import com.bytedance.android.live.base.model.message.ICommonMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CommonTextMessage")
/* renamed from: X.09hY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2483709hY extends BaseLiveMessage implements ICommonMessage {

    @SerializedName("user")
    public User a;

    @SerializedName(Scene.SCENE_SERVICE)
    public String b;

    @SerializedName("public_area_common")
    public PublicAreaCommon c;

    @Override // com.bytedance.android.live.base.model.message.ICommonMessage
    public final IBaseUser getUser() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.a;
    }

    public C2483709hY() {
        this.type = MessageType.COMMON_TEXT;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.c == null) {
            this.c = new PublicAreaCommon();
        }
        return this.c;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }
}
