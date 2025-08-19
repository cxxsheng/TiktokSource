package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963160b3v {

    @SerializedName("enable_mix_card")
    public final boolean LIZ;

    @SerializedName("enable_cny_pendant")
    public final boolean LIZIZ;

    @SerializedName("enable_full_screen")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963160b3v) {
            return CheckNpe.checkEqual(((C963160b3v) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MixCardToLokiExp$Config:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C963160b3v() {
        this(false, false, false);
    }

    public C963160b3v(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
