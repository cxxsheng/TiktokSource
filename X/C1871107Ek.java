package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.OChannelLastestShowMessage")
/* renamed from: X.07Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1871107Ek extends BaseLiveMessage {

    @SerializedName("start_ts")
    public long a;

    @SerializedName("showlist_schema")
    public String b;

    public C1871107Ek() {
        this.type = MessageType.OFFICIAL_CHANNEL_LATEST_SHOW_MESSAGE;
    }
}
