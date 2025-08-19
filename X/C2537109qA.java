package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.UploadCoverMessage")
/* renamed from: X.09qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2537109qA extends BaseLiveMessage {

    @SerializedName("msg_type")
    public long a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Text b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Text c;

    @SerializedName("tips_title")
    public Text d;

    @SerializedName("tips_url")
    public String e;

    public final Text LJIILJJIL() {
        return this.c;
    }

    public final Text LJIILLIIL() {
        return this.d;
    }

    public final String LJIJ() {
        return this.e;
    }

    public final Text LJIJI() {
        return this.b;
    }

    public C2537109qA() {
        this.type = MessageType.COVER_MESSAGE;
    }
}
