package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201420hGD {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final FeedPauseFeedInfo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1201420hGD)) {
            return false;
        }
        C1201420hGD c1201420hGD = (C1201420hGD) obj;
        return Intrinsics.areEqual(this.LIZ, c1201420hGD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1201420hGD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1201420hGD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1201420hGD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1201420hGD.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        FeedPauseFeedInfo feedPauseFeedInfo = this.LJ;
        return iHashCode + (feedPauseFeedInfo != null ? feedPauseFeedInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPauseSearchAiMiddleParams(placeholder=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", enterFromSecond=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(", feedPauseInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1201420hGD(String str, String enterFrom, String enterFromSecond, String enterMethod, FeedPauseFeedInfo feedPauseFeedInfo) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = str;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterFromSecond;
        this.LIZLLL = enterMethod;
        this.LJ = feedPauseFeedInfo;
    }
}
