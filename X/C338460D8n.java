package X;

import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338460D8n {
    public PromotionPackResponse LIZ;
    public final String LIZIZ;
    public long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C338460D8n) {
            return CheckNpe.checkEqual(((C338460D8n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionResponseCacheStruct:%s,%s,%s", LIZ());
    }

    public C338460D8n(PromotionPackResponse curResponse, String awemeId, long j) {
        Intrinsics.checkNotNullParameter(curResponse, "curResponse");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = curResponse;
        this.LIZIZ = awemeId;
        this.LIZJ = j;
    }
}
