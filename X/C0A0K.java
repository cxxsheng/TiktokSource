package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LowPcuGuideData;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LowPcuGuideMessage")
/* renamed from: X.0A0K, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0K extends BaseLiveMessage {

    @SerializedName("low_pcu_guide_info")
    public LowPcuGuideData a;

    public C0A0K() {
        this.type = MessageType.LOW_PCU_GUIDE;
    }
}
