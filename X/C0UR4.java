package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UR4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UR4 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("config_list")
    public final List<C783360UhP> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UR4) {
            return CheckNpe.checkEqual(((C0UR4) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentInflateConfigWithEnable:%s,%s", LIZJ());
    }

    public final List<C783360UhP> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0UR4() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C0UR4(boolean z, List<C783360UhP> configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        this.LIZ = z;
        this.LIZIZ = configList;
    }
}
