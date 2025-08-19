package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UR5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UR5 {

    @SerializedName("policy")
    public final List<C01NU> LIZ;

    public final List<C01NU> LIZ() {
        return this.LIZ;
    }

    public C0UR5() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WeakNetConfigList:%s", this.LIZ);
    }

    public C0UR5(List<C01NU> configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        this.LIZ = configList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UR5)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UR5) obj).LIZ}, new Object[]{this.LIZ});
    }
}
