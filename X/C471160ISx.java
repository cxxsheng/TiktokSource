package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471160ISx {

    @SerializedName("bitrate_select_record_playlist_checking_len")
    public final int LIZ;

    @SerializedName("enable_bitrate_select_records")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471160ISx) {
            return CheckNpe.checkEqual(((C471160ISx) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BitrateSelectRecordConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C471160ISx() {
        this(5, 0);
    }

    public C471160ISx(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
