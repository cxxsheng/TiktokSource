package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.data.SecretChatInfo")
/* renamed from: X.0ATI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATI {

    @SerializedName("owner_uid")
    public long LIZ;

    @SerializedName("guest_uid")
    public long LIZIZ;

    @SerializedName("status")
    public long LIZJ;

    @SerializedName("user_avatar_thumb_map")
    public Map<Long, ImageModel> LIZLLL;
}
