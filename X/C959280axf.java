package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959280axf {

    @SerializedName("titleTextHeight")
    public final boolean LIZ;

    @SerializedName("centerWidth")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959280axf) {
            return CheckNpe.checkEqual(((C959280axf) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleBarFixConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C959280axf() {
        this(true, true);
    }

    public C959280axf(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
