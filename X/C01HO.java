package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.01HO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HO {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("white_list")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01HO) {
            return CheckNpe.checkEqual(((C01HO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouteCombineSettings:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C01HO() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C01HO(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
