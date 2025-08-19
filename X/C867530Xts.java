package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867530Xts {
    public static final /* synthetic */ int LJI = 0;
    public final View LIZ;
    public final DuxTextView LIZIZ;
    public final DuxTextView LIZJ;
    public final ViewGroup LIZLLL;
    public boolean LJ;
    public final int LJFF;

    public C867530Xts(View view) {
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2v_res_0x7f0a04d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._48__res_0x7f0aca39);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = C1175330ga8.LJ("#FF161823");
    }

    public final void LIZ(Aweme aweme) {
        String labelName;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        String adsWatchLiveString;
        AwemeTextLabelModel waterfallLabel;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        String adsWatchLiveString2 = null;
        if (awemeRawAdLIZIZ2 != null && (waterfallLabel = awemeRawAdLIZIZ2.getWaterfallLabel()) != null) {
            labelName = waterfallLabel.getLabelName();
        } else {
            labelName = null;
        }
        if (labelName != null && labelName.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (adsWatchLiveString = awemeRawAdLIZIZ.getAdsWatchLiveString()) == null || adsWatchLiveString.length() == 0)) {
            this.LIZ.setVisibility(8);
            return;
        }
        this.LIZ.setVisibility(0);
        SearchAdDataUtils.INSTANCE.handleDualBrandAdTag(AwemeRawAdExtensions.LIZIZ(aweme), this.LIZIZ);
        DuxTextView duxTextView = this.LIZJ;
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            adsWatchLiveString2 = awemeRawAdLIZIZ3.getAdsWatchLiveString();
        }
        duxTextView.setText(adsWatchLiveString2);
        boolean z2 = MixMultiColumnExperiment.LIZJ;
        if (z2) {
            ViewGroup.LayoutParams layoutParams = this.LIZJ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            ViewGroup.LayoutParams layoutParams2 = this.LIZIZ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, marginLayoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, marginLayoutParams2);
        }
        int i = this.LJFF;
        if (z2 && C0Z8X.LIZ(this.LIZ.getContext())) {
            this.LIZLLL.setBackgroundColor(i);
        }
        if (this.LJ) {
            this.LIZ.setVisibility(8);
        }
    }
}
