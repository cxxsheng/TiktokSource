package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.09hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2484509hg extends BaseLiveMessage {

    @SerializedName("burst_time_remain_seconds")
    public long a;

    @SerializedName("multiple")
    public long b;

    @SerializedName("property_icon")
    public ImageModel c;

    @SerializedName("property_definition_id")
    public long d;

    public C2484509hg() {
        this.type = MessageType.TURN_TABLE_BURST_V2;
    }
}
