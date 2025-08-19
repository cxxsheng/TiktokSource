package X;

import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163950gHm {
    public final SearchSugEntity LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1163950gHm) {
            return CheckNpe.checkEqual(((C1163950gHm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EcSliceSugNaData:%s,%s,%s,%s", LIZ());
    }

    public C1163950gHm(int i, SearchSugEntity entity, String requestId, String keyword) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = entity;
        this.LIZIZ = requestId;
        this.LIZJ = i;
        this.LIZLLL = keyword;
    }
}
