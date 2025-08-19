package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1447890nfk {

    @SerializedName("timestamp")
    public long LIZ;

    @SerializedName("room")
    public Room LIZIZ;

    @SerializedName("resolution_config")
    public C1447880nfj LIZJ;

    public final C1447880nfj LIZ() {
        return this.LIZJ;
    }

    public final Room LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(C1447880nfj c1447880nfj) {
        this.LIZJ = c1447880nfj;
    }

    public final void LJ(Room room) {
        this.LIZIZ = room;
    }

    public final void LJFF(long j) {
        this.LIZ = j;
    }
}
