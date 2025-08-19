package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0aeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947320aeN {

    @SerializedName("subscribed")
    public boolean LIZ;

    @SerializedName("scheduled_time_text")
    public String LIZIZ = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZJ = "";

    @SerializedName("appointment_id")
    public long LIZLLL;

    @SerializedName("scheduled_time")
    public int LJ;

    @SerializedName("scheduled_date")
    public int LJFF;

    @SerializedName("next_live_start_time")
    public int LJI;

    @SerializedName("scheduled_weekdays")
    public List<Integer> LJII;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final List<Integer> LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }
}
