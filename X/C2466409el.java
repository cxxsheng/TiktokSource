package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ContentOpenTrackReportMessage")
/* renamed from: X.09el, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466409el extends BaseLiveMessage {

    @SerializedName("event_type")
    public int a;

    @SerializedName("event_time")
    public long b;

    @SerializedName("unique_id")
    public String c;

    @SerializedName("open_room_id")
    public String d;

    @SerializedName("biz_extra")
    public String e;

    public C2466409el() {
        this.type = MessageType.TRACK_REPORT_MESSAGE;
    }
}
