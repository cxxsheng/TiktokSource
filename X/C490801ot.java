package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C490801ot {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("clear_on_unbind")
    public final boolean LIZIZ;

    @SerializedName("nb_replacement")
    public final List<String> LIZJ;

    @SerializedName("configs")
    public final JsonObject LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C490801ot) {
            return CheckNpe.checkEqual(((C490801ot) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdComponentPowerDowngradeConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C490801ot() {
        this(false, false, new ArrayList(), new JsonObject());
    }

    public C490801ot(boolean z, boolean z2, List<String> nbReplacement, JsonObject configs) {
        Intrinsics.checkNotNullParameter(nbReplacement, "nbReplacement");
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = nbReplacement;
        this.LIZLLL = configs;
    }
}
