package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseEnablePageAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.services.DppPauseSettingImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857370XdU {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        Integer numLJI;
        if (DetailPagePauseConfig.LIZ() && (numLJI = DetailPagePauseConfig.LIZJ().LJI()) != null && numLJI.intValue() == 2) {
            return true;
        }
        return false;
    }

    public static int LIZ(Context context) {
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context) - 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static boolean LIZJ(String str) {
        if (DetailPagePauseConfig.LIZ() && ArraysKt___ArraysKt.contains((String[]) DetailPagePauseEnablePageAB.LIZIZ.getValue(), str)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme, String str) {
        if (aweme == null || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn() || aweme.isAd() || aweme.isStory() || !DetailPagePanelConfig.LIZIZ() || !LIZJ(str) || !DppPauseSettingImpl.LIZIZ().isOpen() || !DetailPagePauseConfig.LIZJ().LIZ().contains(Integer.valueOf(aweme.getAwemeType()))) {
            return false;
        }
        return true;
    }
}
