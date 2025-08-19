package X;

import Y.ARunnableS380S0100000_44;
import com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.19a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21604419a3 extends AbstractC1321470kNq<String> {
    public final /* synthetic */ C21604219a1 a;

    public C21604419a3(C21604219a1 c21604219a1) {
        this.a = c21604219a1;
    }

    @Override // X.AbstractC1321470kNq
    public final void LIZ(String str) {
        C21604219a1 c21604219a1;
        Aweme aweme;
        boolean z;
        String str2 = str;
        this.a.S = str2.equalsIgnoreCase("startPlayAnimation");
        C21604219a1 c21604219a12 = this.a;
        C0YU2 c0yu2 = c21604219a12.f4523J;
        if (c0yu2 != null) {
            if (c21604219a12.S && c21604219a12.T) {
                z = true;
            } else {
                z = false;
            }
            c0yu2.LJIILIIL = z;
        }
        if (!str2.equals("stopPlayAnimation")) {
            if (str2.equals("startPlayAnimation")) {
                if (C1347910l4U.LIZ(c21604219a12.g) && (aweme = (c21604219a1 = this.a).h) != null) {
                    FeedAnimDelayHelper feedAnimDelayHelper = c21604219a1.P0;
                    String aid = aweme.getAid();
                    if (aid != null) {
                        feedAnimDelayHelper.LIZLLL = aid;
                    } else {
                        feedAnimDelayHelper.getClass();
                    }
                }
                C21604219a1 c21604219a13 = this.a;
                FeedAnimDelayHelper feedAnimDelayHelper2 = c21604219a13.P0;
                Aweme aweme2 = c21604219a13.h;
                ARunnableS380S0100000_44 aRunnableS380S0100000_44 = new ARunnableS380S0100000_44(this, 53);
                feedAnimDelayHelper2.getClass();
                feedAnimDelayHelper2.LIZ(aweme2, "AvatarAnimation", aRunnableS380S0100000_44, "AvatarAnimation");
                return;
            }
            return;
        }
        c21604219a12.P0.LJ("AvatarAnimation", "AvatarAnimation2");
        this.a.LJJLIIJ();
    }
}
