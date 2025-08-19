package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TH {

    @SerializedName("first_group_id")
    public final String LIZ;

    @SerializedName("second_group_id")
    public final String LIZIZ;

    @SerializedName("event")
    public final String LIZJ;

    @SerializedName("filter")
    public final Map<String, String[]> LIZLLL;

    @SerializedName("operation")
    public final C03TK LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TH) {
            return CheckNpe.checkEqual(((C03TH) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecondaryMobGenInfo:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String[]> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C03TK LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C03TH(String secondGroupId, String event, C03TK operation) {
        this("group_id", secondGroupId, event, MapsKt__MapsKt.emptyMap(), operation);
        Intrinsics.checkNotNullParameter(secondGroupId, "secondGroupId");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(operation, "operation");
    }

    public C03TH(String firstGroupId, String secondGroupId, String event, Map<String, String[]> filters, C03TK operation) {
        Intrinsics.checkNotNullParameter(firstGroupId, "firstGroupId");
        Intrinsics.checkNotNullParameter(secondGroupId, "secondGroupId");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.LIZ = firstGroupId;
        this.LIZIZ = secondGroupId;
        this.LIZJ = event;
        this.LIZLLL = filters;
        this.LJ = operation;
    }
}
