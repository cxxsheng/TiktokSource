package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.035n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8288035n {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("callers")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8288035n) {
            return CheckNpe.checkEqual(((C8288035n) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestTagSettingsV3CallerConfig:%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C8288035n() {
        this(true, CollectionsKt__CollectionsKt.mutableListOf("all"));
    }

    public C8288035n(boolean z, List<String> callers) {
        Intrinsics.checkNotNullParameter(callers, "callers");
        this.LIZ = z;
        this.LIZIZ = callers;
    }
}
