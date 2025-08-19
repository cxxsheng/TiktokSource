package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489301oe<T> {

    @SerializedName("path_list")
    public final List<T> LIZ;

    public final List<T> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiMockDataParamsBean:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C489301oe(List<? extends T> pathList) {
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        this.LIZ = pathList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C489301oe)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C489301oe) obj).LIZ}, new Object[]{this.LIZ});
    }
}
