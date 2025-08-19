package X;

import com.bytedance.android.live.base.model.message.IAnchorBoostData;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.AnchorBoost")
/* renamed from: X.09cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2451309cK implements IAnchorBoostData {

    @SerializedName("event_name")
    public int LIZ;

    @SerializedName("anchor_id")
    public int LIZIZ;

    @SerializedName("live_id")
    public int LIZJ;

    @SerializedName("event_type")
    public int LIZLLL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJ;

    @Override // com.bytedance.android.live.base.model.message.IAnchorBoostData
    public final String getContent() {
        return this.LJ;
    }
}
