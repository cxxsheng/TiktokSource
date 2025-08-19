package X;

import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.api.feed.Banner")
/* renamed from: X.1IFL, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFL {

    @SerializedName("banners")
    public List<C1IFJ> LIZ;

    @SerializedName("total")
    public int LIZIZ;

    @SerializedName("background")
    public ImageModelLive LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("switch_type")
    public int LJ;

    @SerializedName("banners_type")
    public int LJFF;
}
