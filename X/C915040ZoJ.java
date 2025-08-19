package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915040ZoJ {

    @SerializedName("anchor_enable")
    public boolean LIZ;

    @SerializedName("audience_enable")
    public boolean LIZIZ;

    @SerializedName("ignore_class_prefixs")
    public String LIZLLL;

    @SerializedName("java_heap_used_percent")
    public int LIZJ = 80;

    @SerializedName("count_filter")
    public int LJ = 1;

    @SerializedName("top_n")
    public int LJFF = 100;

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
