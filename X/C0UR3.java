package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UR3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UR3 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("config_list")
    public final List<C792140UvZ> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UR3) {
            return CheckNpe.checkEqual(((C0UR3) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorInflateConfigWithEnable:%s,%s", LIZJ());
    }

    public final List<C792140UvZ> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0UR3() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C0UR3(boolean z, List<C792140UvZ> configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        this.LIZ = z;
        this.LIZIZ = configList;
    }
}
