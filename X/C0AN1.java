package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.announce.AnnouncementDynamicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.api.moment.LiveDynamicDetailsForAnchorResponse")
/* renamed from: X.0AN1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AN1 {

    @SerializedName("max_time")
    public long LIZ;

    @SerializedName("has_more")
    public boolean LIZIZ;

    @SerializedName("push_status")
    public long LIZJ;

    @SerializedName("is_announcement_available")
    public boolean LIZLLL;

    @SerializedName("has_video_permission")
    public boolean LJ;

    @SerializedName("pending_release_count")
    public long LJFF;

    @SerializedName("anchor_nick_name")
    public String LJI = "";

    @SerializedName("anchor_avatar")
    public ImageModel LJII;

    @SerializedName("announcement_data")
    public List<AnnouncementDynamicInfo> LJIIIIZZ;

    @SerializedName("preview_data")
    public List<C265670AMo> LJIIIZ;

    @SerializedName("history_data")
    public List<C2384501IFx> LJIIJ;

    @SerializedName("hide_all_history")
    public boolean LJIIJJI;

    @SerializedName("banner")
    public List<BannerInRoom> LJIIL;

    @SerializedName("preview_guide_publish_data")
    public C265700AMr LJIILIIL;
}
