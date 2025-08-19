package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.CeremonyMessage")
/* renamed from: X.09Z1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09Z1 extends BaseLiveMessage {

    @SerializedName("items")
    public List<C09Z0> a;

    @SerializedName("max_push_delay_time")
    public long b;

    public C09Z1() {
        this.type = MessageType.CEREMONY_MESSAGE;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CeremonyMessage{items=");
        sb.append(this.a);
        sb.append(", maxPushDelayTime=");
        sb.append(this.b);
        sb.append(", isLocalInsertMsg=");
        sb.append(this.isLocalInsertMsg);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", localTimestamp=");
        sb.append(this.localTimestamp);
        sb.append(", baseMessage=");
        sb.append(getBaseMessage());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
