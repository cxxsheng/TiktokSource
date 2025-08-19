package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.IToolbarItemMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;

@ProtoMessage("webcast.im.ToolbarItemMessage")
/* renamed from: X.09Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428109Wq extends BaseLiveMessage implements IToolbarItemMessage {

    @SerializedName("toolbar_item_id")
    public int a;

    @SerializedName("action_type")
    public int b;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> c;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int d = 1;

    @SerializedName("bubble_config")
    public C0A11 e = new C0A11();

    @SerializedName("behaviour_params")
    public C09VT f;

    public C2428109Wq() {
        this.type = MessageType.TOOLBAR_ITEM_MESSAGE;
    }
}
