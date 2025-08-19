package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C437701gK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("create_limit_count")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C437701gK) {
            return CheckNpe.checkEqual(((C437701gK) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnouncementOptV2:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public C437701gK() {
        this(false, 4);
    }

    public C437701gK(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
