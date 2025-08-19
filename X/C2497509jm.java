package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.HighlightDataVideo")
/* renamed from: X.09jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2497509jm extends AbstractC1595250rVQ {

    @SerializedName(Scene.SCENE_SERVICE)
    public String a;

    @SerializedName("video_pin_id")
    public long b;

    @SerializedName("url")
    public String c;

    @SerializedName("item_id")
    public long d;

    @SerializedName("item_type")
    public long e;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String f;

    @SerializedName("nick_name")
    public String g;

    @SerializedName("msg_id")
    public long h;

    @SerializedName("role")
    public long i;

    @SerializedName("pin_common")
    public PinCommon j;

    @Override // X.InterfaceC1595370rVc
    public final String getCommentContent() {
        return null;
    }

    @Override // X.InterfaceC1595370rVc
    public final long getMessageId() {
        return this.h;
    }
}
