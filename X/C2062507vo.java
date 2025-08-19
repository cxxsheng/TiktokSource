package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2062507vo {

    @SerializedName("right_slide_in")
    public final boolean LIZ;

    @SerializedName("effective_rits")
    public final List<Integer> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2062507vo) {
            return CheckNpe.checkEqual(((C2062507vo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdJumpIMTimeCostOptimizeConfig:%s,%s", LIZIZ());
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C2062507vo() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C2062507vo(boolean z, List<Integer> effectiveRits) {
        Intrinsics.checkNotNullParameter(effectiveRits, "effectiveRits");
        this.LIZ = z;
        this.LIZIZ = effectiveRits;
    }
}
