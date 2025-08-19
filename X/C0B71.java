package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0B71, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B71 {

    @SerializedName("track_context")
    public JsonObject LIZ;

    @SerializedName("context")
    public C287100B6z LIZIZ;

    @SerializedName("tab_data")
    public List<? extends C2284211EMe> LIZJ;

    @SerializedName("origin_track_context")
    public Room LIZLLL;

    public C0B71() {
        this(null, null, null, null);
    }

    public C0B71(JsonObject jsonObject, C287100B6z c287100B6z, List<? extends C2284211EMe> list, Room room) {
        this.LIZ = jsonObject;
        this.LIZIZ = c287100B6z;
        this.LIZJ = list;
        this.LIZLLL = room;
    }
}
