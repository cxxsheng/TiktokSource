package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;

@ProtoMessage("webcast.im.CommonGuideMessage")
/* renamed from: X.0A7J, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A7J extends BaseLiveMessage {

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int a;

    @SerializedName("main_content")
    public Text b;

    @SerializedName("secondary_content")
    public List<C2471609fb> c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("button_content")
    public Text e;

    @SerializedName("button_action_schema")
    public String f;

    @SerializedName("button_icon")
    public ImageModel g;

    @SerializedName("duration")
    public long h;

    @IgnoreProtoFieldCheck
    @SerializedName("is_rounded_icon")
    public boolean i;

    public C0A7J() {
        this.type = MessageType.COMMON_GUIDE;
    }
}
