package X;

import com.bytedance.android.livesdk.chatroom.model.interact.GiftIcon;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.GiftCycleReleaseMessage")
/* renamed from: X.07JJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07JJ extends BaseLiveMessage {

    @SerializedName("release_id")
    public long a;

    @SerializedName("gift_icon")
    public GiftIcon b;

    @SerializedName("gift_ids")
    public List<Long> c;

    public final GiftIcon LJIILJJIL() {
        return this.b;
    }

    public final long LJIILLIIL() {
        return this.a;
    }

    public final List<Long> getGiftIds() {
        return this.c;
    }

    public C07JJ() {
        this.type = MessageType.GIFT_CYCLE_RELEASE_MESSAGE;
    }
}
