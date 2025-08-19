package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0bDN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969020bDN {
    public static final C969020bDN LIZLLL = new C969020bDN();

    @SerializedName("auto_stop_time")
    public int LIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("min_stop_time")
    public int LIZIZ = 1000;

    @SerializedName("max_stop_time")
    public int LIZJ = 3000;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(int i) {
        this.LIZ = i;
    }

    public final void LJ(int i) {
        this.LIZJ = i;
    }

    public final void LJFF(int i) {
        this.LIZIZ = i;
    }
}
