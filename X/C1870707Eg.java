package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CNYReward")
/* renamed from: X.07Eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1870707Eg extends BaseLiveMessage {

    @SerializedName("award_content")
    public String a;

    @SerializedName("banner_content")
    public String b;

    public C1870707Eg() {
        this.type = MessageType.CNY_REWARD_MESSAGE;
    }
}
