package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.07vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2062307vm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("interest_binders")
    public final List<C20964083b> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2062307vm) {
            return CheckNpe.checkEqual(((C2062307vm) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorDynamicConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C20964083b> LIZIZ() {
        return this.LIZIZ;
    }

    public C2062307vm() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C2062307vm(boolean z, List<C20964083b> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
