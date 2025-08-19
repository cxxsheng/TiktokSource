package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.WelfareProjectOperateMessage")
/* renamed from: X.09jC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2493909jC extends BaseLiveMessage {

    @SerializedName("op_type")
    public int a;

    @SerializedName("project")
    public WelfareProjectInfo b;

    public C2493909jC() {
        this.type = MessageType.WELFARE_PROJECT_OPERATE_MESSAGE;
    }
}
