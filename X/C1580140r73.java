package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.room_channel.GetChannelUserListResponse.UserInfo")
/* renamed from: X.0r73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1580140r73 {

    @SerializedName("user")
    public User LIZ;

    @SerializedName("is_owner")
    public boolean LIZIZ;

    @SerializedName("invited_by")
    public boolean LIZJ;

    @SerializedName("invited_by_nick_name")
    public String LIZLLL;

    @SerializedName("need_permit")
    public boolean LJ;
}
