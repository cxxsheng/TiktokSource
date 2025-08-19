package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.DouplusMessage")
/* renamed from: X.09au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2442509au extends BaseLiveMessage {

    @SerializedName("promotion")
    public long a;

    public C2442509au() {
        this.type = MessageType.DOU_PLUS_MESSAGE;
    }
}
