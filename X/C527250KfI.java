package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527250KfI {

    @SerializedName("auto_clean_limit")
    public final long LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C527250KfI) {
            return CheckNpe.checkEqual(((C527250KfI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClassroomSettings$Material:%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C527250KfI(long j) {
        this.LIZ = j;
    }
}
