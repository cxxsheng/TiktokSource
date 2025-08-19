package X;

import Y.AObjectS522S0100000_44;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;

/* renamed from: X.19a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21604519a4 extends AbstractC1321470kNq<Boolean> {
    public final /* synthetic */ C21604219a1 a;

    public C21604519a4(C21604219a1 c21604219a1) {
        this.a = c21604219a1;
    }

    @Override // X.AbstractC1321470kNq
    public final void LIZ(Boolean bool) {
        boolean z;
        Boolean bool2 = bool;
        this.a.T = bool2.booleanValue();
        C21604219a1 c21604219a1 = this.a;
        C0YU2 c0yu2 = c21604219a1.f4523J;
        if (c0yu2 != null) {
            if (c21604219a1.S && c21604219a1.T) {
                z = true;
            } else {
                z = false;
            }
            c0yu2.LJIILIIL = z;
        }
        if (bool2.booleanValue()) {
            this.a.b.LJJ(new AObjectS522S0100000_44(this, 17));
        } else {
            this.a.b.LJJ(new AObjectS522S0100000_44(this, 18));
        }
        C21604219a1 c21604219a12 = this.a;
        FeedShareIconView feedShareIconView = c21604219a12.F;
        boolean z2 = c21604219a12.T;
        int followStatus = c21604219a12.h.getFollowStatus();
        C21604219a1 c21604219a13 = this.a;
        int i = c21604219a13.k;
        c21604219a13.h.isLike();
        feedShareIconView.LIZJ(followStatus, i, z2);
    }
}
