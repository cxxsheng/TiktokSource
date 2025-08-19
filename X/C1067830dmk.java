package X;

import Y.ARunnableS360S0100000_24;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import t.TimonTransmit;

/* renamed from: X.0dmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1067830dmk extends AbstractC1321470kNq<AwemeCommentCount> {
    public final /* synthetic */ C1077430e2E a;

    public C1067830dmk(C1077430e2E c1077430e2E) {
        this.a = c1077430e2E;
    }

    @Override // X.AbstractC1321470kNq
    public final void LIZ(AwemeCommentCount awemeCommentCount) {
        AwemeCommentCount awemeCommentCount2 = awemeCommentCount;
        if (!C1052020dNF.LJIILL(this.a.LJJJLIIL()) && this.a.LJJJLIIL().LIZ.equals(awemeCommentCount2.LIZ)) {
            Aweme aweme = this.a.h;
            if (aweme != null && aweme.getStatistics() != null) {
                this.a.h.getStatistics().setCommentCount(awemeCommentCount2.LIZIZ);
            }
            TimonTransmit.android_view_View_post(this.a.c, new ARunnableS360S0100000_24(this, 2));
        }
    }
}
