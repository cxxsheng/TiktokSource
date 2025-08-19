package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.VsPanelMessage")
/* renamed from: X.07Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1870507Ee extends BaseLiveMessage implements InterfaceC1711906gM {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject a;

    @Override // X.InterfaceC1711906gM
    public final JsonObject getExtra() {
        return this.a;
    }

    public C1870507Ee() {
        this.type = MessageType.VS_PANEL_MESSAGE;
    }
}
