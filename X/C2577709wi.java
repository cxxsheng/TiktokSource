package X;

import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.SecretChatMessage")
/* renamed from: X.09wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2577709wi extends BaseLiveMessage implements InterfaceC1586800rHn, InterfaceC1588040rJn, IPublicScreenMessage {

    @SerializedName("user")
    public User a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName("display_text")
    public IText c;

    @SerializedName("type")
    public long d;

    @SerializedName("public_area_common")
    public PublicAreaCommon e;

    @SerializedName("suffix_text")
    public IText f;

    @Override // X.InterfaceC1588040rJn
    public final boolean enablePanel() {
        return true;
    }

    @Override // X.InterfaceC1588040rJn
    public final C2582509xU getStatusInfo() {
        return null;
    }

    @Override // X.InterfaceC1588040rJn
    public final boolean isSecretChat() {
        return true;
    }

    @Override // X.InterfaceC1588040rJn
    public final void setStatusInfo(C2582509xU c2582509xU) {
    }

    @Override // X.InterfaceC1586800rHn
    public final User I() {
        return this.a;
    }

    @Override // X.InterfaceC1586800rHn
    public final IText getDisplayText() {
        return this.c;
    }

    @Override // X.InterfaceC1586800rHn
    public final IBaseUser getSender() {
        return this.a;
    }

    @Override // X.InterfaceC1586800rHn
    public final IText getSuffixText() {
        return this.f;
    }

    @Override // X.InterfaceC1588040rJn
    public final IBaseUser getUser() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.a;
    }

    public C2577709wi() {
        this.type = MessageType.SECRET_CHAT;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.e == null) {
            this.e = new PublicAreaCommon();
        }
        return this.e;
    }
}
