package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQR {

    @SerializedName("right_items")
    public final List<String> LIZ;

    @SerializedName("bottom_right_items")
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQR) {
            return CheckNpe.checkEqual(((C0IQR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractiveItems:%s,%s", LIZ());
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C0IQR() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C0IQR(List<String> right, List<String> bottomRight) {
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        this.LIZ = right;
        this.LIZIZ = bottomRight;
    }
}
