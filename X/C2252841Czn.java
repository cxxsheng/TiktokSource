package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.room.LiveTabResponse.Resp")
/* renamed from: X.1Czn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252841Czn {

    @SerializedName("has_more")
    public Boolean LIZ;

    @SerializedName("room")
    public Room LIZIZ;

    @SerializedName("replays")
    public List<C2252761Czf> LIZJ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final List<C2252761Czf> LIZIZ() {
        return this.LIZJ;
    }

    public final Room LIZJ() {
        return this.LIZIZ;
    }
}
