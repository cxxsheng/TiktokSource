package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.PriceTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YF2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YF2 {
    public final View LIZ;
    public final PriceTextView LIZIZ;
    public final DmtTextView LIZJ;
    public int LIZLLL;
    public final int LJ;
    public float LJFF;
    public float LJI;
    public float LJII;

    public C0YF2(View mContainerView, PriceTextView mPriceView, DmtTextView mScalesView) {
        Intrinsics.checkNotNullParameter(mContainerView, "mContainerView");
        Intrinsics.checkNotNullParameter(mPriceView, "mPriceView");
        Intrinsics.checkNotNullParameter(mScalesView, "mScalesView");
        this.LIZ = mContainerView;
        this.LIZIZ = mPriceView;
        this.LIZJ = mScalesView;
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mContainerView.getContext(), R.color.__res_0x7f060156);
        this.LJFF = 13.0f;
        this.LJI = 17.0f;
        this.LJII = 17.0f;
    }
}
