package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.FollowGuideMessage")
/* renamed from: X.09q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536209q1 extends BaseLiveMessage {

    @SerializedName("duration")
    public long a = 4000;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName("avatarUrl")
    public ImageModel c;

    @SerializedName("giftId")
    public long d;

    @SerializedName("hourRankInfo")
    public String e;

    @SerializedName("popupReason")
    public String f;

    public final ImageModel LJIILJJIL() {
        return this.c;
    }

    public final String getContent() {
        return this.b;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public C2536209q1() {
        this.type = MessageType.FOLLOW_GUIDE;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        return !StringUtils.isEmpty(this.b);
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public final void setContent(String str) {
        this.b = str;
    }
}
