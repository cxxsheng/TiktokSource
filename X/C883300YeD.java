package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.viewmodel.QuestionnaireStatusEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883300YeD {
    public final QuestionnaireStatusEnum LIZ;
    public final C883330YeG LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C883300YeD)) {
            return false;
        }
        C883300YeD c883300YeD = (C883300YeD) obj;
        return this.LIZ == c883300YeD.LIZ && Intrinsics.areEqual(this.LIZIZ, c883300YeD.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C883330YeG c883330YeG = this.LIZIZ;
        return iHashCode + (c883330YeG == null ? 0 : c883330YeG.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuestionnaireStatus(status=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C883300YeD(QuestionnaireStatusEnum status, C883330YeG c883330YeG) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = c883330YeG;
    }
}
