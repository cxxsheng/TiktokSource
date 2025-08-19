package X;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ygg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884830Ygg {
    public final SearchResultParam LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InnerSearchEvent:%s", this.LIZ);
    }

    public C884830Ygg(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C884830Ygg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C884830Ygg) obj).LIZ}, new Object[]{this.LIZ});
    }
}
