package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.VerificationCodeMessage")
/* renamed from: X.09g5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2474609g5 extends BaseLiveMessage {

    @SerializedName("id")
    public long a;

    @SerializedName("duration")
    public long b;

    public C2474609g5() {
        this.type = MessageType.VERIFY_CODE_MESSAGE;
    }
}
