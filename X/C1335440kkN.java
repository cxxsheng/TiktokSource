package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335440kkN {

    @SerializedName("music_detail_page_enabled")
    public final boolean LIZ;

    @SerializedName("music_use_major_ugid")
    public final boolean LIZIZ;

    @SerializedName("trends_detail_page_enabled")
    public final boolean LIZJ;

    @SerializedName("trends_use_major_ugid")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1335440kkN) {
            return CheckNpe.checkEqual(((C1335440kkN) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UgId2Config:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C1335440kkN() {
        this(false, false, false, false);
    }

    public C1335440kkN(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
