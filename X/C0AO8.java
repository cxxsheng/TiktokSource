package X;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.LinkerCrossRoomUpdateContent")
/* renamed from: X.0AO8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AO8 {

    @SerializedName("from_room_id")
    public long LIZ;

    @SerializedName("to_room_id")
    public long LIZIZ;

    @SerializedName("update_info")
    public Map<String, String> LIZJ;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> LIZLLL;

    @SerializedName("version")
    public long LJ;

    @SerializedName("linker_content_map")
    public Map<Long, RoomLinkerContent> LJFF;

    @SerializedName("client_ui_info")
    public ClientUIInfo LJI;
}
