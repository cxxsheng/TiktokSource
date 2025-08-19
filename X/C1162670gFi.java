package X;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162670gFi {
    public final SearchResultParam LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateSearchKeyWordEvent:%s", this.LIZ);
    }

    public C1162670gFi(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1162670gFi)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1162670gFi) obj).LIZ}, new Object[]{this.LIZ});
    }
}
