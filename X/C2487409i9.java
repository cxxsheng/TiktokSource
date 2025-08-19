package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.VerifyDecisionMessage")
/* renamed from: X.09i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487409i9 extends BaseLiveMessage {

    @SerializedName("decision_conf")
    public String a;

    @SerializedName("check_reason")
    public String b;

    @SerializedName("pop_time")
    public long c;

    public C2487409i9() {
        this.type = MessageType.VERIFY_DECISION_CODE_MESSAGE;
    }
}
