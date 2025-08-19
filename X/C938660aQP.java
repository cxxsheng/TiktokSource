package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;

/* renamed from: X.0aQP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938660aQP {

    @SerializedName(Constants.APP_ID)
    public int LIZ;

    @SerializedName("device_id")
    public long LIZIZ;

    @SerializedName("user_id")
    public long LIZJ;

    @SerializedName("event_list")
    public List<C938390aPy> LIZLLL;

    @SerializedName("type")
    public int LJ;

    @SerializedName("timestamp")
    public long LJFF;

    @SerializedName("extend")
    public Map<String, String> LJI;

    public final void LJFF() {
        this.LJ = 1;
    }

    public final void LIZ(int i) {
        this.LIZ = i;
    }

    public final void LIZIZ(long j) {
        this.LIZIZ = j;
    }

    public final void LIZJ(List<C938390aPy> list) {
        this.LIZLLL = list;
    }

    public final void LIZLLL(Map<String, String> map) {
        this.LJI = map;
    }

    public final void LJ(long j) {
        this.LJFF = j;
    }

    public final void LJI(long j) {
        this.LIZJ = j;
    }
}
