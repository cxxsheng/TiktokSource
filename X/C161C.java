package X;

import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.161C, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C161C {
    public final PoiAwemeTagRateCardStruct LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C161C) {
            return CheckNpe.checkEqual(((C161C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCommentLynxCard$LynxCommentCardData:%s,%s,%s", LIZ());
    }

    public C161C(PoiAwemeTagRateCardStruct struct, Map<String, Object> logParams, Map<String, Object> schemaExtraQuery) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        Intrinsics.checkNotNullParameter(schemaExtraQuery, "schemaExtraQuery");
        this.LIZ = struct;
        this.LIZIZ = logParams;
        this.LIZJ = schemaExtraQuery;
    }
}
