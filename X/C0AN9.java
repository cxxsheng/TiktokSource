package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.BattleTitleConfig")
/* renamed from: X.0AN9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AN9 {

    @SerializedName("new_icon")
    public ImageModel LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("scheme")
    public String LIZJ;

    @SerializedName("hotsoon_scheme")
    public String LIZLLL;
}
