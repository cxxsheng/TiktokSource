package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931890aFU {

    @SerializedName("room")
    public Room LIZ;

    @SerializedName("user")
    public User LIZIZ;

    @SerializedName("status")
    public int LIZJ;

    public final void LJ() {
        this.LIZJ = 1;
    }

    public final Room LIZ() {
        return this.LIZ;
    }

    public final User LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(Room room) {
        this.LIZ = room;
    }
}
