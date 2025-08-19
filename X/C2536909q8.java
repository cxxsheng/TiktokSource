package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.NotifyMessage")
/* renamed from: X.09q8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536909q8 extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName("notify_type")
    public long b;

    @SerializedName("notify_class")
    public int c;

    @SerializedName("schema")
    public String d;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public RoomNotifyMessageExtra e;

    @SerializedName("user")
    public User f;

    @SerializedName("biz_scene")
    public String g;

    @IgnoreProtoDecode
    public int h;

    public final RoomNotifyMessageExtra LJIILJJIL() {
        return this.e;
    }

    public final int LJIILLIIL() {
        return this.c;
    }

    public final long LJIJ() {
        return this.b;
    }

    public final User getUser() {
        return this.f;
    }

    public C2536909q8() {
        this.type = MessageType.ROOM_NOTIFY;
    }

    public final String getScene() {
        String str = this.g;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getSchema() {
        String str = this.d;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public final void LJIJI(RoomNotifyMessageExtra roomNotifyMessageExtra) {
        this.e = roomNotifyMessageExtra;
    }

    public final void setSchema(String str) {
        this.d = "";
    }
}
