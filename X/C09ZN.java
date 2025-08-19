package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ShowEffectMessage")
/* renamed from: X.09ZN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZN extends BaseLiveMessage {

    @SerializedName("flash_operating_place")
    public boolean a;

    public C09ZN() {
        this.type = MessageType.VS_SHOW_EFFECT;
    }
}
