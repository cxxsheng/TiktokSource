package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.DisableLeftScrollForRecall;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232510i4M extends C21538219Ar {
    public final FragmentActivity LIZIZ;

    public C1232510i4M(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ = activity;
    }

    @Override // X.C21538219Ar
    public final boolean LIZJ(int i) {
        Aweme awemeAl1;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        if (i == -1) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivity = this.LIZIZ;
            c565630M0g.getClass();
            if (C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed") && ((awemeAl1 = C2002107m4.al1(this.LIZIZ)) == null || awemeAl1.getAuthor() == null || (((Boolean) DisableLeftScrollForRecall.LIZ.getValue()).booleanValue() && awemeAl1.getAwemeType() == -1))) {
                return false;
            }
        }
        return true;
    }
}
