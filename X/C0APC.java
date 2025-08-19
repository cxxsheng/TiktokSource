package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.BattleRivalTag")
/* renamed from: X.0APC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APC {

    @SerializedName("bg_image")
    public ImageModel LIZ;

    @SerializedName("icon_image")
    public ImageModel LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZJ;

    @SerializedName("font_color")
    public String LIZLLL;
}
