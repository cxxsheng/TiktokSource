package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Ax3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283460Ax3 {

    @SerializedName("resource_ids")
    public final List<String> LIZ;

    @SerializedName("fragments")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C283460Ax3) {
            return CheckNpe.checkEqual(((C283460Ax3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FragmentCheckModel:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C283460Ax3() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C283460Ax3(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
