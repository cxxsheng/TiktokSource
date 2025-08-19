package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;

/* renamed from: X.1D9C, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D9C {
    public static final /* synthetic */ int LIZLLL = 0;
    public boolean LIZ;
    public boolean LIZIZ;
    public String LIZJ;

    public C1D9C() {
        throw null;
    }

    public final boolean LIZ() {
        throw null;
    }

    public final void LIZIZ() {
        this.LIZ = false;
        this.LIZIZ = false;
        C23474091p.LIZ(R.id.gqb, null);
        throw null;
    }

    public final void LIZLLL() {
        View viewLIZJ;
        if (C1855070yGU.LIZIZ.LIZJ().LJIIL(C1846170y28.LIZ)) {
            return;
        }
        if (IMFeedShareGuideBarExperiment.LIZJ()) {
            viewLIZJ = LIZJ(3);
        } else {
            if (IMFeedShareGuideBarExperiment.LIZLLL()) {
                viewLIZJ = LIZJ(4);
            }
            this.LIZ = true;
        }
        if (viewLIZJ != null) {
            throw null;
        }
        this.LIZ = true;
    }

    public final View LIZJ(int i) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(null, R.id.gqb);
        if (viewGroup == null) {
            return null;
        }
        if (viewGroup.getChildCount() > 0) {
            return viewGroup;
        }
        C1GPY c1gpy = C1GPY.LIZIZ;
        throw null;
    }
}
