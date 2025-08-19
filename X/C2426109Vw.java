package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.PictureTextStyle;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.HighlightDataImCommon")
/* renamed from: X.09Vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2426109Vw extends AbstractC1595250rVQ {

    @SerializedName(Scene.SCENE_SERVICE)
    public String a;

    @SerializedName("pin_id")
    public long b;

    @SerializedName("msg_id")
    public long c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String d;

    @SerializedName("display_text")
    public Text e;

    @SerializedName("pin_common")
    public PinCommon f;

    @SerializedName("picture_text_style")
    public PictureTextStyle g;

    @Override // X.InterfaceC1595370rVc
    public final String getCommentContent() {
        return null;
    }

    @Override // X.InterfaceC1595370rVc
    public final long getMessageId() {
        return this.c;
    }
}
