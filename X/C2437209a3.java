package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.MediaLiveReplayVidMessage")
/* renamed from: X.09a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2437209a3 extends BaseLiveMessage {

    @SerializedName("vid")
    public String a;

    public C2437209a3() {
        setType(MessageType.MEDIA_REPLAY);
    }
}
