package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNC, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LNC {
    public final List<Aweme> LIZ;
    public final AbstractC1023460cdB<?, ?> LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LNC)) {
            return false;
        }
        C0LNC c0lnc = (C0LNC) obj;
        return Intrinsics.areEqual(this.LIZ, c0lnc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lnc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lnc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0lnc.LIZLLL) && this.LJ == c0lnc.LJ;
    }

    public final int hashCode() {
        List<Aweme> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = this.LIZIZ;
        int iHashCode2 = (iHashCode + (abstractC1023460cdB == null ? 0 : abstractC1023460cdB.hashCode())) * 31;
        Aweme aweme = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.LIZLLL;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterCommentCardInputData(awemes=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", targetAweme=");
        sb.append(this.LIZJ);
        sb.append(", eventType=");
        sb.append(this.LIZLLL);
        sb.append(", mCurIndex=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LNC(List<? extends Aweme> list, AbstractC1023460cdB<?, ?> abstractC1023460cdB, Aweme aweme, String str, int i) {
        this.LIZ = list;
        this.LIZIZ = abstractC1023460cdB;
        this.LIZJ = aweme;
        this.LIZLLL = str;
        this.LJ = i;
    }
}
