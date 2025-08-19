package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.UnionAnchorMessage")
/* renamed from: X.07Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1870407Ed extends BaseLiveMessage {

    @SerializedName("text")
    public String a;

    @SerializedName("schema")
    public Map<String, String> b;

    @SerializedName("duration")
    public int c;

    public C1870407Ed() {
        this.type = MessageType.UNION_LIVE_NOTICE_MESSAGE;
    }
}
