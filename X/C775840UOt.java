package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775840UOt {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("combine_visit_times")
    public final int LIZIZ;

    @SerializedName("test_no_online")
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775840UOt) {
            return CheckNpe.checkEqual(((C775840UOt) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotspotPushConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C775840UOt() {
        this(false, 2, false);
    }

    public C775840UOt(boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
    }
}
