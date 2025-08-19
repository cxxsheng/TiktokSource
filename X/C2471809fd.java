package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

@ProtoMessage("webcast.im.InteractOpenAppStatusMessage")
/* renamed from: X.09fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471809fd extends BaseLiveMessage {

    @SerializedName(Constants.APP_ID)
    public String a;

    @SerializedName("status")
    public int b;

    @SerializedName("display_text")
    public String c;

    @SerializedName("anchor_text")
    public String d;

    public C2471809fd() {
        this.type = MessageType.INTERACT_OPEN_APP_STATE_MESSAGE;
    }
}
