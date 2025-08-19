package X;

import com.bytedance.android.live.base.model.FlexImageStruct;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.BubbleConfig")
/* renamed from: X.0A11, reason: invalid class name */
/* loaded from: classes51.dex */
public class C0A11 {
    public static final Text LJIIIZ = new Text();

    @SerializedName("background_image")
    public FlexImageStruct LJ;

    @SerializedName("arrow_image")
    public ImageModel LJFF;

    @SerializedName("icon")
    public ImageModel LJII;

    @SerializedName("landing_icon")
    public ImageModel LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ = "";

    @SerializedName("rich_text")
    public Text LIZIZ = LJIIIZ;

    @SerializedName("scheme_url")
    public String LIZJ = "";

    @SerializedName("duration")
    public int LIZLLL = 3;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJI = "";
}
