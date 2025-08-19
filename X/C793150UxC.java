package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793150UxC {
    public static View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(0, 0, 0, CJPayKotlinExtensionsKt.dp2px(context, 7.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
        linearLayout.setPadding(CJPayKotlinExtensionsKt.dp2px(context, 12.0f), 0, 0, 0);
        return linearLayout;
    }

    public static int LIZIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        VideoItemParams videoItemParams2;
        boolean z = qModel instanceof VideoItemParams;
        Aweme aweme2 = null;
        if (z && (videoItemParams2 = (VideoItemParams) qModel) != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        ABManager aBManager = ABManager.getInstance();
        C793170UxE c793170UxE = C793160UxD.LIZ;
        C793170UxE c793170UxE2 = (C793170UxE) aBManager.getValueSafely(true, "soft_ad_ignore_component", 31744, C793170UxE.class, c793170UxE);
        if (c793170UxE2 != null) {
            c793170UxE = c793170UxE2;
        }
        if ((c793170UxE.LIZ() && aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && !awemeRawAdLIZIZ.isHardAd() && !CommonAdDataBaseUtils.LJJLIIIIJ(aweme2)) || !z || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null || !C405390FoE.LIZIZ(aweme)) {
            return 8;
        }
        return 0;
    }
}
