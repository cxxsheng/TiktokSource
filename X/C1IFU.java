package X;

import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.feed.RankRoundBanner.Item")
/* renamed from: X.1IFU, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFU {

    @SerializedName("icon")
    public ImageModelLive LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("list")
    public List<C1IFR> LIZJ;

    @SerializedName("url")
    public String LIZLLL;

    @SerializedName("background")
    public ImageModelLive LJ;
}
