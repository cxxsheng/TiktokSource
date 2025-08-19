package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.DecorationModifyMessage")
/* renamed from: X.09Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2436809Zz extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String a;

    public C2436809Zz() {
        this.type = MessageType.MODIFY_DECORATION;
    }
}
