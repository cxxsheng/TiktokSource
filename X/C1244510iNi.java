package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.Objects;

/* renamed from: X.0iNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244510iNi {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("suspend_before_privacy")
    public boolean LIZIZ;

    @SerializedName("suspend_basic_mode")
    public boolean LIZJ;

    @SerializedName("suspend_background")
    public boolean LIZLLL;

    @SerializedName("audio_observer_enable")
    public boolean LJ;

    @SerializedName("file_observer_enable")
    public boolean LJFF;

    @SerializedName("undispatch_in_background")
    public boolean LJI;

    @SerializedName("unregister_in_background")
    public boolean LJII;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244510iNi) {
            return CheckNpe.checkEqual(((C1244510iNi) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimonMediaObserverConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1244510iNi() {
        this(false, true, true, true, true, true, true, false);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
    }

    public C1244510iNi(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
    }
}
