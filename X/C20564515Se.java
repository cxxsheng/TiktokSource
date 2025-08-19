package X;

import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564515Se {
    public final long LIZIZ;
    public Function2<? super Boolean, ? super PromotionCommentsDTO, Unit> LIZLLL;
    public int LIZ = 1;
    public PromotionCommentsDTO LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20564515Se)) {
            return false;
        }
        C20564515Se c20564515Se = (C20564515Se) obj;
        return this.LIZ == c20564515Se.LIZ && this.LIZIZ == c20564515Se.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20564515Se.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20564515Se.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        PromotionCommentsDTO promotionCommentsDTO = this.LIZJ;
        int iHashCode = (i2 + (promotionCommentsDTO == null ? 0 : promotionCommentsDTO.hashCode())) * 31;
        Function2<? super Boolean, ? super PromotionCommentsDTO, Unit> function2 = this.LIZLLL;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentResponseCache(requestStatus=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", commentResponse=");
        sb.append(this.LIZJ);
        sb.append(", waitingCallback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20564515Se(long j, Function2 function2) {
        this.LIZIZ = j;
        this.LIZLLL = function2;
    }
}
