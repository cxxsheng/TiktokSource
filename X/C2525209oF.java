package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.BackRecordVideoMessage")
/* renamed from: X.09oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2525209oF extends BaseLiveMessage {

    @SerializedName("m3u8_url")
    public String a;

    @SerializedName("ts_urls")
    public List<String> b;

    @SerializedName("execution_id")
    public String c;

    @SerializedName("succeed")
    public boolean d;

    @SerializedName("start_time")
    public long e;

    @SerializedName("end_time")
    public long f;

    public C2525209oF() {
        this.type = MessageType.ANCHOR_BACK_RECORD_MESSAGE;
    }
}
