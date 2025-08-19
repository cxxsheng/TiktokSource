package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.ToastMessage")
/* renamed from: X.09bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2446409bX extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    public C2446409bX() {
        setType(MessageType.TOAST_MESSAGE);
    }
}
