package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775850UOu {

    @SerializedName("list_preload_count")
    public int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775850UOu) {
            return CheckNpe.checkEqual(((C775850UOu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletCinemaPreloadConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C775850UOu() {
        this(9);
    }

    public C775850UOu(int i) {
        this.LIZ = i;
    }
}
