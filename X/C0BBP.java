package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BBP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BBP {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("rawdata")
    public String LIZ = "";

    @SerializedName("group_id")
    public String LIZIZ = "";
    public String LIZJ = "";
    public JsonObject LIZLLL = new JsonObject();
    public Room LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Room LIZIZ() {
        if (this.LJ == null) {
            Room room = (Room) GsonProtectorUtils.fromJson(GsonHelper.get(), this.LIZ, Room.class);
            this.LJ = room;
            if (room != null) {
                room.setRequestId(this.LIZJ);
            }
        }
        return this.LJ;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
