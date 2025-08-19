package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LiveStreamControlMessage")
/* renamed from: X.07El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1871207El extends BaseLiveMessage {

    @SerializedName("control_params")
    public String a;

    public final String LJIILJJIL() {
        return this.a;
    }

    public C1871207El() {
        this.type = MessageType.STREAM_CONTROL_MESSAGE;
    }
}
