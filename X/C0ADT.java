package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.IDoodleGiftMessage;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.message.model.GiftIMPriority;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.DoodleGiftMessage")
/* renamed from: X.0ADT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADT extends C0ADU implements IDoodleGiftMessage {

    @SerializedName("gift_id")
    public long a;

    @SerializedName("fan_ticket_count")
    public long b;

    @SerializedName("room_fan_ticket_count")
    public long c;

    @SerializedName("compose")
    public String d;

    @SerializedName("priority")
    public GiftIMPriority e;

    @SerializedName("tray_display_text")
    public Text f;

    @SerializedName("public_area_common")
    public PublicAreaCommon g;

    @SerializedName("tray_info")
    public GiftTrayInfo h;

    public C0ADT() {
        this.type = MessageType.DOODLE_GIFT;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (getFromUser() != null) {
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

    public final String toString() {
        Object idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoodleGiftMessage{fromUserId=");
        Object idString2 = 0;
        if (getFromUser() != null) {
            idString = getFromUser().getIdString();
        } else {
            idString = idString2;
        }
        sb.append(idString);
        sb.append(", toUserId=");
        if (getToUser() != null) {
            idString2 = getToUser().getIdString();
        }
        sb.append(idString2);
        sb.append(", giftId=");
        sb.append(this.a);
        sb.append(", fanTicketCount=");
        sb.append(this.b);
        sb.append(", compose=");
        sb.append(GsonProtectorUtils.toJson(GsonHelper.get(), this.d));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
