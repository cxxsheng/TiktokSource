package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.CommentsMessage")
/* renamed from: X.09i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487009i5 extends BaseLiveMessage {

    @SerializedName("user")
    public User a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName("color")
    public String c;

    @SerializedName("back_ground")
    public ImageModel d;

    @SerializedName("action_type")
    public long e;

    @SerializedName("action_content")
    public String f;

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        return true;
    }

    public C2487009i5() {
        this.type = MessageType.COMMENT_IMAGE;
    }
}
