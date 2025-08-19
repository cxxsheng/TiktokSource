package X;

import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.api.linkmic.RivalsResponse.ResponseData")
/* renamed from: X.0ARV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARV {

    @SerializedName("followed_list")
    public List<Room> LIZ;

    @IgnoreProtoFieldCheck
    public List<Room> LIZIZ;

    @SerializedName("recommend_list")
    public List<Room> LIZJ;

    @SerializedName("rival_extra_infos")
    public Map<Long, RivalExtraInfo> LIZLLL;

    @SerializedName("tips")
    public String LJ;

    @SerializedName("search_bar")
    public C0ASA LJFF;

    @SerializedName("tags")
    public Map<Long, C266910ARi> LJI;

    @SerializedName("activity_data")
    public C0ART LJII;

    @SerializedName("tab_locate")
    public int LJIIIIZZ;

    @SerializedName("followedlist_group_name")
    public String LJIIIZ;
}
