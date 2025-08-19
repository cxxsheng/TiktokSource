package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Anw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277810Anw {

    @SerializedName("list")
    public final List<C284360AyV> LIZ;

    public final List<C284360AyV> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FpsMonitorExtraSampleHitExperiment$ExtraEntryList:%s", this.LIZ);
    }

    public C277810Anw(List<C284360AyV> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C277810Anw)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C277810Anw) obj).LIZ}, new Object[]{this.LIZ});
    }
}
