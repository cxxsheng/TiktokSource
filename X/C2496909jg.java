package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.HighlightDataComment")
/* renamed from: X.09jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2496909jg extends AbstractC1595250rVQ {

    @SerializedName(Scene.SCENE_SERVICE)
    public String a;

    @SerializedName("chat_id")
    public long b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("nick_name")
    public String d;

    @SerializedName("commenter_id")
    public long e;

    @SerializedName("commenter_open_id")
    public String f;

    @SerializedName("msg_id")
    public long g;

    @SerializedName("pre_id")
    public long h;

    @SerializedName("pin_common")
    public PinCommon i;

    @Override // X.InterfaceC1595370rVc
    public final String getCommentContent() {
        return this.c;
    }

    @Override // X.InterfaceC1595370rVc
    public final long getMessageId() {
        return this.g;
    }

    public final String LIZ() {
        return UserIdCompat.CC.userId(Long.valueOf(this.e), this.f);
    }
}
