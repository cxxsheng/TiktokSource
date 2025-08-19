package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;

/* renamed from: X.0dGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048100dGv implements InterfaceC1048160dH1 {
    @Override // X.InterfaceC1048160dH1
    public final long LIZ(long j, Aweme aweme) {
        AwemeStatistics statistics;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            return statistics.getCommentCount();
        }
        return j;
    }
}
