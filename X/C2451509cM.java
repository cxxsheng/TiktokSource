package X;

import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.AvatarMessage")
/* renamed from: X.09cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2451509cM extends AbstractC2572609vt {
    public static final int d = ExternalMessageType.EXTERNAL_FORMAT.getMin() + 1;

    @SerializedName("cmd")
    public int a;

    @SerializedName("payload")
    public byte[] b;

    @SerializedName("context")
    public Map<String, String> c;

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public final ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_FORMAT;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return d;
    }
}
