package X;

import com.bytedance.android.live.base.model.FlexImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.RoomBottomMessage")
/* renamed from: X.09vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2572809vv extends BaseLiveMessage {

    @IgnoreProtoFieldCheck
    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName("color")
    public String b;

    @IgnoreProtoFieldCheck
    @SerializedName("traceid")
    public String c;

    @IgnoreProtoFieldCheck
    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("action_content")
    public String e;

    @SerializedName("action_type")
    public String f = "0";

    @SerializedName("push_message_display_time")
    public long g;

    @IgnoreProtoFieldCheck
    @SerializedName("background_image")
    public FlexImageModel h;

    @SerializedName("new_background_image")
    public FlexImageModel i;

    @SerializedName("action_icon")
    public ImageModel j;

    @SerializedName("source")
    public String k;

    @IgnoreProtoFieldCheck
    public transient int l;

    public final ImageModel LJIILJJIL() {
        return this.j;
    }

    public final FlexImageModel LJIILLIIL() {
        return this.i;
    }

    public final long LJIJ() {
        return this.g;
    }

    public final String getActionContent() {
        return this.e;
    }

    public final String getActionType() {
        return this.f;
    }

    public final String getColor() {
        return this.b;
    }

    public final String getContent() {
        return this.a;
    }

    public final String getSource() {
        return this.k;
    }

    public final String getTraceId() {
        return this.c;
    }

    public C2572809vv() {
        this.type = MessageType.ROOM_PUSH;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public final void LJIJI(String str) {
        this.e = str;
    }

    public final void LJIJJ(String str) {
        this.f = str;
    }

    public final void LJJ(ImageModel imageModel) {
        this.d = imageModel;
    }

    public final void LJJI(long j) {
        this.g = j;
    }

    public final void setColor(String str) {
        this.b = str;
    }

    public final void setContent(String str) {
        this.a = str;
    }

    public final void setSource(String str) {
        this.k = str;
    }

    public final void setTraceId(String str) {
        this.c = str;
    }
}
