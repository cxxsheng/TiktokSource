package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0W3W, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3W {

    @SerializedName("user_id")
    public final long LIZ;

    @SerializedName("im_count")
    public final int LIZIZ;

    @SerializedName("notice_count")
    public final int LIZJ;

    @SerializedName("is_fresh")
    public boolean LIZLLL;

    @SerializedName("last_msg_time")
    public long LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0W3W) {
            return CheckNpe.checkEqual(((C0W3W) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiAccountNoticeStruct:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public C0W3W() {
        this(0L, 0, 0, false, 0L);
    }

    public C0W3W(long j, int i, int i2, boolean z, long j2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = j2;
    }
}
