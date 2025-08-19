package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ShowLinkedLiveRoomsMessage.ShowLinkedLiveRoomInfo")
/* renamed from: X.09fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2473609fv {

    @SerializedName("owner_user_id")
    public long LIZ;

    @SerializedName("room_id")
    public long LIZIZ;

    @SerializedName("room_title")
    public String LIZJ;

    @SerializedName("avatar_thumb")
    public ImageModel LIZLLL;

    @SerializedName("avatar_medium")
    public ImageModel LJ;

    @SerializedName("avatar_large")
    public ImageModel LJFF;
}
