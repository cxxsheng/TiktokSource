package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944500aZp {

    @SerializedName("anchor_enable")
    public boolean LIZ;

    @SerializedName("audience_enable")
    public boolean LIZLLL;

    @SerializedName("upload_strategy")
    public String LIZIZ = "slardar";

    @SerializedName("dump_strategy")
    public int LIZJ = 1;

    @SerializedName("crop")
    public boolean LJ = true;

    @SerializedName("java_heap_used_percent")
    public int LJFF = 80;

    @SerializedName("interval")
    public long LJI = 86400000;

    public final long LIZ() {
        long j = this.LJI;
        if (j < 3600000) {
            return 3600000L;
        }
        return j;
    }
}
