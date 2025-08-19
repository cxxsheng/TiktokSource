package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CarSeriesInfoMessage")
/* renamed from: X.09eB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2462809eB extends BaseLiveMessage {

    @SerializedName("action_type")
    public long a;

    @SerializedName("series_id")
    public long b;

    @SerializedName("series_name")
    public String c;

    @SerializedName("official_price")
    public String d;

    @SerializedName("image_url")
    public String e;

    public C2462809eB() {
        this.type = MessageType.CAR_SERIES_INFO_MESSAGE;
    }
}
