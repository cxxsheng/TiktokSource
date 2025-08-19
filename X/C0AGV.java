package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.User.OwnRoom")
/* renamed from: X.0AGV, reason: invalid class name */
/* loaded from: classes51.dex */
public class C0AGV implements C0AGW {

    @SerializedName("room_ids")
    public List<Long> LIZ;

    @SerializedName("room_ids_str")
    public List<String> LIZIZ;

    @SerializedName("room_ids_display")
    public List<Integer> LIZJ;

    public final List<Long> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }
}
