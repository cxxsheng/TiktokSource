package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FeedbackEntrance;
import com.ss.android.ugc.aweme.miniluna.share.FeedbackPageFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093010eRM {
    public final FeedbackEntrance LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final FeedbackPageFrom LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1093010eRM)) {
            return false;
        }
        C1093010eRM c1093010eRM = (C1093010eRM) obj;
        return this.LIZ == c1093010eRM.LIZ && Intrinsics.areEqual(this.LIZIZ, c1093010eRM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1093010eRM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1093010eRM.LIZLLL) && Intrinsics.areEqual(this.LJ, c1093010eRM.LJ) && this.LJFF == c1093010eRM.LJFF;
    }

    public final int hashCode() {
        FeedbackEntrance feedbackEntrance = this.LIZ;
        int iHashCode = (feedbackEntrance == null ? 0 : feedbackEntrance.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareFeedbackInfo(type=");
        sb.append(this.LIZ);
        sb.append(", lyricId=");
        sb.append(this.LIZIZ);
        sb.append(", lyricTransId=");
        sb.append(this.LIZJ);
        sb.append(", queueId=");
        sb.append(this.LIZLLL);
        sb.append(", queueType=");
        sb.append(this.LJ);
        sb.append(", pageFrom=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1093010eRM(FeedbackEntrance feedbackEntrance, String str, String str2, String str3, String str4, FeedbackPageFrom pageFrom) {
        Intrinsics.checkNotNullParameter(pageFrom, "pageFrom");
        this.LIZ = feedbackEntrance;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = pageFrom;
    }
}
