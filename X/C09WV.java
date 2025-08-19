package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.PopularCardMessage")
/* renamed from: X.09WV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WV extends BaseLiveMessage {

    @SerializedName("popular_card_info")
    public C09Y7 a;

    public final C09Y7 LJIILJJIL() {
        return this.a;
    }

    public C09WV() {
        this.type = MessageType.POPULAR_CARD_MESSAGE;
    }
}
