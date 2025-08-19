package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.data.RoomChannelData")
/* renamed from: X.0AQ5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQ5 {

    @SerializedName("status")
    public int LIZ;

    @SerializedName("channel_list")
    public List<C1579700r6L> LIZIZ;

    @SerializedName("limit_of_num")
    public int LIZJ;

    @SerializedName("can_create")
    public boolean LIZLLL;

    @SerializedName("can_link_mic")
    public boolean LJ;

    @SerializedName("background")
    public ImageModel LJFF;

    @SerializedName("hide_landscape")
    public boolean LJI;

    @SerializedName("support_room_channel_mode")
    public int LJII;

    @SerializedName("user_in_fans_group_map")
    public Map<Long, Boolean> LJIIIIZZ;
}
