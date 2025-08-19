package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.KTVContestSupportMessage")
/* renamed from: X.09eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2464309eQ extends BaseLiveMessage {

    @SerializedName("support_count")
    public long a;

    @SerializedName("supportee_id")
    public long b;

    @SerializedName("supportor_id")
    public long c;

    @SerializedName("song_id")
    public long d;

    @SerializedName("song_unique_id")
    public long e;

    public C2464309eQ() {
        this.type = MessageType.KTV_CONTEST_SUPPORT_MESSAGE;
    }
}
