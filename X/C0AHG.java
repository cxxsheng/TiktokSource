package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.LinkerUsers")
/* renamed from: X.0AHG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHG {

    @SerializedName("count")
    public int LIZ;

    @SerializedName("users_info")
    public List<User> LIZIZ;
}
