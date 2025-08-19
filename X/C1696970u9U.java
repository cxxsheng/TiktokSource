package X;

import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletHighlightContinuePlayService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696970u9U {
    public final String LIZ;
    public final String LIZIZ;
    public final PlayletHighlightContinuePlayService.PlayletHighlightRecordType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1696970u9U) {
            return CheckNpe.checkEqual(((C1696970u9U) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletHighlightContinuePlayService$PlayletHighlightRecord:%s,%s,%s", LIZ());
    }

    public C1696970u9U(String awemeId, String highlightItemId, PlayletHighlightContinuePlayService.PlayletHighlightRecordType type) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(highlightItemId, "highlightItemId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = awemeId;
        this.LIZIZ = highlightItemId;
        this.LIZJ = type;
    }
}
