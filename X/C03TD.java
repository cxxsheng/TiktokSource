package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TD, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TD {

    @SerializedName("group_id")
    public final String LIZ;

    @SerializedName("act")
    public final String LIZIZ;

    @SerializedName("event")
    public final String LIZJ;

    @SerializedName("operation")
    public final C03TE LIZLLL;

    @SerializedName("filter")
    public final Map<String, String[]> LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TD) {
            return CheckNpe.checkEqual(((C03TD) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NameMobGenInfo:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String[]> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C03TE LJ() {
        return this.LIZLLL;
    }

    public C03TD() {
        this("group_id", "", "", new C03TE(0), MapsKt__MapsKt.emptyMap());
    }

    public C03TD(String groupId, String name, String event, C03TE operation, Map<String, String[]> filters) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.LIZ = groupId;
        this.LIZIZ = name;
        this.LIZJ = event;
        this.LIZLLL = operation;
        this.LJ = filters;
    }
}
