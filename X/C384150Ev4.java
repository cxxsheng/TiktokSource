package X;

import com.bytedance.kmp.live.ug.livetab.capsule.feedup.FeedFollowUpVisitData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ev4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384150Ev4 {
    public final String LIZ;
    public final FeedFollowUpVisitData LIZIZ;

    public C384150Ev4() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384150Ev4)) {
            return false;
        }
        C384150Ev4 c384150Ev4 = (C384150Ev4) obj;
        return Intrinsics.areEqual(this.LIZ, c384150Ev4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384150Ev4.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        FeedFollowUpVisitData feedFollowUpVisitData = this.LIZIZ;
        return iHashCode + (feedFollowUpVisitData == null ? 0 : feedFollowUpVisitData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CapsuleUIState(title=");
        sb.append(this.LIZ);
        sb.append(", feedUpData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C384150Ev4(int i) {
        this("直播发现", null);
    }

    public C384150Ev4(String title, FeedFollowUpVisitData feedFollowUpVisitData) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = feedFollowUpVisitData;
    }
}
