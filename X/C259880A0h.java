package X;

import com.bytedance.android.live.base.model.data.DisplayControlInfo;
import com.bytedance.android.live.base.model.message.ILikeMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LikeMessage")
/* renamed from: X.0A0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C259880A0h extends C2536709q6 implements ILikeMessage {

    @SerializedName("total")
    public long d;

    @SerializedName("count")
    public int e;

    @SerializedName("display_control_info")
    public DisplayControlInfo f;

    @SerializedName("linkmic_guest_uid")
    public long g;

    @SerializedName(Scene.SCENE_SERVICE)
    public String h = "";

    @SerializedName("public_area_common")
    public PublicAreaCommon i;

    @Override // com.bytedance.android.live.base.model.message.ILikeMessage
    public final DisplayControlInfo getLikeDisplayInfo() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.message.ILikeMessage
    public final String getScene() {
        return this.h;
    }

    @Override // com.bytedance.android.live.base.model.message.ILikeMessage
    public final long getTotal() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.b;
    }

    public C259880A0h() {
        this.type = MessageType.LIKE_MESSAGE;
    }

    @Override // com.bytedance.android.live.base.model.message.ILikeMessage
    public final String getLinkmicGuestUid() {
        long j = this.g;
        if (j > 0) {
            return String.valueOf(j);
        }
        return "";
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.i == null) {
            this.i = new PublicAreaCommon();
        }
        return this.i;
    }
}
