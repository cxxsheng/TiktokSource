package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.GiftIMPriority;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.NobleUpgradeMessage")
/* renamed from: X.0A02, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A02 extends C0ADU {

    @SerializedName("open_url")
    public String a;

    @SerializedName("background_pop")
    public ImageModel b;

    @SerializedName("background_normal")
    public ImageModel c;

    @SerializedName("display_style")
    public int d;

    @SerializedName("priority")
    public GiftIMPriority e;

    public C0A02() {
        this.type = MessageType.NOBLE_UPGRADE_MESSAGE;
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
