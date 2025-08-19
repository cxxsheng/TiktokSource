package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.BrotherhoodMessage")
/* renamed from: X.07Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1870607Ef extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    public final String getContent() {
        return this.a;
    }

    public C1870607Ef() {
        this.type = MessageType.FRATERNITY_MESSAGE;
    }
}
