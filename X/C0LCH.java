package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LCH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCH {

    @SerializedName("cache_clear_intervel")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LCH) {
            return CheckNpe.checkEqual(((C0LCH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralPostDownloadConfig$Config:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C0LCH() {
        this(14);
    }

    public C0LCH(int i) {
        this.LIZ = i;
    }
}
