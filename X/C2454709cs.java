package X;

import com.bytedance.android.live.base.model.message.IAnchorBoostData;
import com.bytedance.android.live.base.model.message.IAnchorBoostMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.AnchorBoostMessage")
/* renamed from: X.09cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2454709cs extends BaseLiveMessage implements IAnchorBoostMessage {

    @SerializedName("data")
    public C2451309cK a;

    @SerializedName("public_area_common")
    public PublicAreaCommon b;

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IAnchorBoostMessage
    public final IAnchorBoostData getBoostData() {
        return this.a;
    }

    public C2454709cs() {
        this.type = MessageType.ANCHOR_BOOST_MESSAGE;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        C2451309cK c2451309cK = this.a;
        if (c2451309cK != null && !StringUtils.isEmpty(c2451309cK.LJ)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.b == null) {
            this.b = new PublicAreaCommon();
        }
        return this.b;
    }
}
