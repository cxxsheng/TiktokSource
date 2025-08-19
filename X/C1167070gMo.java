package X;

import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167070gMo {
    public final SearchSugResponse LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchSugData:%s", this.LIZ);
    }

    public C1167070gMo(SearchSugResponse sugResponse) {
        Intrinsics.checkNotNullParameter(sugResponse, "sugResponse");
        this.LIZ = sugResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1167070gMo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1167070gMo) obj).LIZ}, new Object[]{this.LIZ});
    }
}
