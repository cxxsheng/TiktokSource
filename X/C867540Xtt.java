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

/* renamed from: X.0Xtt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867540Xtt {
    public static final /* synthetic */ int LIZJ = 0;
    public final View LIZ;
    public final DuxTextView LIZIZ;

    public C867540Xtt(View view) {
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2v_res_0x7f0a04d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZ(Aweme aweme) {
        String labelName;
        boolean z;
        AwemeTextLabelModel waterfallLabel;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (waterfallLabel = awemeRawAdLIZIZ.getWaterfallLabel()) != null) {
            labelName = waterfallLabel.getLabelName();
        } else {
            labelName = null;
        }
        if (labelName != null && labelName.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && this.LIZ.getVisibility() != 8) {
            this.LIZ.setVisibility(0);
            SearchAdDataUtils.INSTANCE.handleDualBrandAdTag(AwemeRawAdExtensions.LIZIZ(aweme), this.LIZIZ);
            if (MixMultiColumnExperiment.LIZJ) {
                ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, marginLayoutParams);
                return;
            }
            return;
        }
        this.LIZ.setVisibility(8);
    }
}
