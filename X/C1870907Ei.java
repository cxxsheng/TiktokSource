package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.PromptMessage")
/* renamed from: X.07Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1870907Ei extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName("user")
    public User b;

    @IgnoreProtoFieldCheck
    @SerializedName("duration")
    public int c;

    public C1870907Ei() {
        this.type = MessageType.PROMPTER_MESSAGE;
    }
}
