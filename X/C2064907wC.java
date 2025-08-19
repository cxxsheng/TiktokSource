package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2064907wC {

    @SerializedName("multi_legal_id")
    public final List<Integer> LIZ;

    @SerializedName("multi_style_threshold")
    public final float LIZIZ;

    @SerializedName("disable_opt")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2064907wC) {
            return CheckNpe.checkEqual(((C2064907wC) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveGameUniversalLayoutConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C2064907wC() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2102, 2202, 2003}), 0.65f, true);
    }

    public C2064907wC(List<Integer> multiRenderLegalId, float f, boolean z) {
        Intrinsics.checkNotNullParameter(multiRenderLegalId, "multiRenderLegalId");
        this.LIZ = multiRenderLegalId;
        this.LIZIZ = f;
        this.LIZJ = z;
    }
}
