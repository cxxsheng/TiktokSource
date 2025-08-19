package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CommonPopupMessage")
/* renamed from: X.09eF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463209eF extends BaseLiveMessage {

    @SerializedName("schema_url")
    public String a;

    @SerializedName("anchor_pop_up")
    public boolean b;

    public C2463209eF() {
        this.type = MessageType.COMMON_POPUP_MESSAGE;
    }
}
