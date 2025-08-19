package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01vI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C530501vI {

    @SerializedName("sfw_async_detect")
    public final Map<String, List<String>> LIZ;

    public final Map<String, List<String>> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckControl:%s", this.LIZ);
    }

    public C530501vI() {
        this(MapsKt__MapsKt.mapOf(TuplesKt.to("appjump", CollectionsKt__CollectionsJVMKt.listOf("true")), TuplesKt.to("route_trace", CollectionsKt__CollectionsJVMKt.listOf("false"))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C530501vI(Map<String, ? extends List<String>> map) {
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C530501vI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C530501vI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
