package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0iET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238780iET {

    @SerializedName("feed_wait_timeout")
    public long LIZ = 5000;

    @SerializedName("concurrent_work_size")
    public int LIZIZ = 1;

    @SerializedName("strategy")
    public int LIZJ;

    @SerializedName("delay_config")
    public Map<Integer, Long> LIZLLL;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final Map<Integer, Long> LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }
}
