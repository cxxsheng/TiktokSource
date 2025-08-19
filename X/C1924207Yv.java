package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CommonToastMessage")
/* renamed from: X.07Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1924207Yv extends BaseLiveMessage {

    @SerializedName("discardable")
    public boolean a;

    @SerializedName("immediate")
    public boolean b;

    @SerializedName("duration")
    public int c;

    @SerializedName("background_color_start")
    public String d = "#ff9d5c";

    @SerializedName("background_color_end")
    public String e = "#ff9d5c";

    @SerializedName("text_color")
    public String f = "#ffffff";

    @SerializedName("position")
    public int g = 1;

    @SerializedName("top_img")
    public ImageModel h;

    @SerializedName("top_img_width")
    public int i;

    @SerializedName("top_img_height")
    public int j;

    @SerializedName("show_mongolia_layer")
    public boolean k;

    public C1924207Yv() {
        this.type = MessageType.COMMON_TOAST;
    }
}
