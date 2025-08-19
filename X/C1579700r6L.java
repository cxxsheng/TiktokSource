package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.RoomChannelInfo")
/* renamed from: X.0r6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579700r6L {

    @SerializedName("room_channel_mode")
    public int LIZ;

    @SerializedName("channel_id")
    public long LIZIZ;

    @SerializedName("token")
    public String LIZJ;

    @SerializedName("is_owner")
    public boolean LIZLLL;

    @SerializedName("member_count")
    public long LJ;

    @SerializedName("channel_name")
    public String LJFF;

    @SerializedName("top_user")
    public List<User> LJI;

    @SerializedName("need_approval_user")
    public User LJII;

    @SerializedName("owner")
    public User LJIIIIZZ;

    @SerializedName("max_member_count")
    public long LJIIIZ;

    @SerializedName("create_type")
    public long LJIIJ;

    @SerializedName("create_app_id")
    public long LJIIJJI;

    @SerializedName("secret_chat_info")
    public C0ATI LJIIL;

    @SerializedName("enable_announcement")
    public Boolean LJIILIIL = Boolean.TRUE;

    @SerializedName("disable_member_invite")
    public Boolean LJIILJJIL = Boolean.FALSE;

    @SerializedName("fans_create_info")
    public C266750AQs LJIILL;

    @SerializedName("invite_disable_toast")
    public String LJIILLIIL;

    @SerializedName("rtc_ext_info")
    public RoomChannelRtcExtInfo LJIIZILJ;
}
