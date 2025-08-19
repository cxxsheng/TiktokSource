package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1Caf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2237261Caf {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("intervals")
    public long LIZIZ;

    @SerializedName("frequencyThreshold")
    public int LIZJ;

    public final long LIZ() {
        long j = this.LIZIZ;
        if (j < 60000) {
            return 60000L;
        }
        return j;
    }
}
