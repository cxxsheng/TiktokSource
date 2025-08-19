package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.api.feed.Banner")
/* renamed from: X.0AHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264270AHe {

    @SerializedName("banners")
    public List<C264250AHc> LIZ;

    @SerializedName("total")
    public int LIZIZ;

    @SerializedName("background")
    public ImageModel LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("switch_type")
    public int LJ;

    @SerializedName("banners_type")
    public int LJFF;

    public final List<C264250AHc> LIZ() {
        return this.LIZ;
    }
}
