package X;

import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.android.livesdk.room.data.RoomError;
import org.json.JSONObject;

/* renamed from: X.0Zw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919870Zw6 {
    public final int LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final long LIZLLL;
    public RoomError LJ;
    public EnterRoomErrorResult LJFF;
    public String LJI;
    public String LJII;

    public final boolean LIZ() {
        int i = this.LIZ;
        if (i != 102 && i != 122 && i != 124 && i != 105 && i != 106 && i != 108 && i != 109) {
            return false;
        }
        return true;
    }

    public C919870Zw6(int i, String str, long j) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZLLL = j;
    }

    public C919870Zw6(int i, long j, JSONObject jSONObject) {
        this.LIZ = i;
        this.LIZIZ = "fetch failed because the pull_url isn't valid";
        this.LIZJ = jSONObject;
        this.LIZLLL = j;
    }
}
