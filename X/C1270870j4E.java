package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0j4E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270870j4E {

    @SerializedName("start_timestamp")
    public final Long LIZ;

    @SerializedName("end_timestamp")
    public final Long LIZIZ;

    public final boolean LIZ(long j) {
        Long l;
        Long l2 = this.LIZ;
        if (l2 == null || (l = this.LIZIZ) == null || j > l.longValue() || l2.longValue() > j) {
            return false;
        }
        return true;
    }

    public C1270870j4E(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
