package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915030ZoI {

    @SerializedName("anchor_enable")
    public boolean LIZ;

    @SerializedName("audience_enable")
    public boolean LIZIZ;

    @SerializedName("java_heap_used_percent")
    public int LIZJ = 80;

    @SerializedName("interval")
    public long LIZLLL = 86400000;

    public final long LIZ() {
        long j = this.LIZLLL;
        if (j < 3600000) {
            return 3600000L;
        }
        return j;
    }
}
