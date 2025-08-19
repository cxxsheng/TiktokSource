package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966160b8l {

    @SerializedName("audio_duration")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966160b8l) {
            return CheckNpe.checkEqual(((C966160b8l) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SAMIExtraData:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C966160b8l() {
        this(0);
    }

    public C966160b8l(int i) {
        this.LIZ = i;
    }
}
