package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.ContentOpenIntentRecognitionMessage")
/* renamed from: X.09Wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2427609Wl extends BaseLiveMessage {

    @SerializedName("result")
    public List<C2427809Wn> a;

    public C2427609Wl() {
        this.type = MessageType.RECOGNITION;
    }
}
