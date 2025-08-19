package X;

import com.bytedance.android.ec.model.response.PromotionCommentTagsDTO;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564615Sf {
    public final long LIZIZ;
    public Function2<? super Boolean, ? super PromotionCommentTagsDTO, Unit> LIZLLL;
    public int LIZ = 1;
    public PromotionCommentTagsDTO LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20564615Sf)) {
            return false;
        }
        C20564615Sf c20564615Sf = (C20564615Sf) obj;
        return this.LIZ == c20564615Sf.LIZ && this.LIZIZ == c20564615Sf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20564615Sf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20564615Sf.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        PromotionCommentTagsDTO promotionCommentTagsDTO = this.LIZJ;
        int iHashCode = (i2 + (promotionCommentTagsDTO == null ? 0 : promotionCommentTagsDTO.hashCode())) * 31;
        Function2<? super Boolean, ? super PromotionCommentTagsDTO, Unit> function2 = this.LIZLLL;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTagResponseCache(requestStatus=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", tagResponse=");
        sb.append(this.LIZJ);
        sb.append(", waitingCallback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20564615Sf(long j, Function2 function2) {
        this.LIZIZ = j;
        this.LIZLLL = function2;
    }
}
