package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ExhibitionTopLeftMessage")
/* renamed from: X.09jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2493709jA extends BaseLiveMessage {

    @SerializedName("display_text")
    public Text a;

    @SerializedName("top_title")
    public String b;

    @SerializedName("gift_icon")
    public ImageModel c;

    @SerializedName("exhibition_entrance_url")
    public String d;

    public C2493709jA() {
        this.type = MessageType.EXHIBITION_TOP_LEFT;
    }
}
