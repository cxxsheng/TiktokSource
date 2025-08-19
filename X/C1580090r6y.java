package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.room_channel.GetChannelUserListResponse.ResponseData")
/* renamed from: X.0r6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580090r6y {

    @SerializedName("has_more")
    public boolean LIZ;

    @SerializedName("is_full")
    public boolean LIZIZ;

    @SerializedName("total")
    public int LIZJ;

    @SerializedName("max_member_count")
    public int LIZLLL;

    @SerializedName("user_list")
    public List<C1580140r73> LJ;
}
