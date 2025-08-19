package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1439, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1439 {

    @SerializedName("enable_all_stream")
    public boolean LIZ;

    @SerializedName("enable_first_stream")
    public boolean LIZIZ;

    @SerializedName("enable_dynamic_label")
    public boolean LIZJ;

    @SerializedName("enable_relation_label")
    public boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1439) {
            return CheckNpe.checkEqual(((AnonymousClass1439) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowSkylightLiveEnrichStyleConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public AnonymousClass1439() {
        this(false, false, false, false);
    }

    public AnonymousClass1439(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
