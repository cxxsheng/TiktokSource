package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.DouplusIndicatorMessage")
/* renamed from: X.09eH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463409eH extends BaseLiveMessage {

    @SerializedName("number")
    public int a;

    @SerializedName("status")
    public int b;

    @SerializedName("toast")
    public String c;

    @SerializedName("buyer_nickname")
    public String d;

    public C2463409eH() {
        this.type = MessageType.DOU_PLUS_INDICATOR_MESSAGE;
    }
}
