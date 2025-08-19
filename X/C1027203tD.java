package X;

import O.O;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBottomArea;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfSeparateText;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03tD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1027203tD {
    public static void LIZ(View view, CoinPendantConf confData, int i) {
        TextView textView;
        float fIntValue;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(confData, "confData");
        if (view == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4r);
        CoinPendantConfSeparateText bubbleTitle = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            CoinPendantConfBottomArea bottomArea = confData.getBottomArea();
            if (bottomArea != null) {
                bubbleTitle = bottomArea.getBubbleTitle();
            }
            if (bubbleTitle == null) {
                UIUtils.setViewVisibility(view, 8);
                return;
            }
            if (i <= 0) {
                UIUtils.setViewVisibility(view, 8);
            }
            String addStr = String.valueOf(i);
            Intrinsics.checkNotNullParameter(addStr, "addStr");
            String contentPrefix = bubbleTitle.getContentPrefix();
            String str = "";
            if (contentPrefix == null) {
                contentPrefix = "";
            }
            String contentSuffix = bubbleTitle.getContentSuffix();
            if (contentSuffix == null) {
                contentSuffix = "";
            }
            new StringBuilder();
            textView.setText(O.C(contentPrefix, addStr, contentSuffix));
            new StringBuilder();
            textView.setContentDescription(O.C(contentPrefix, addStr, contentSuffix));
            Integer textSize = bubbleTitle.getTextSize();
            if (textSize != null) {
                fIntValue = textSize.intValue();
            } else {
                fIntValue = 0.0f;
            }
            textView.setTextSize(fIntValue);
            String textColor = bubbleTitle.getTextColor();
            if (textColor != null) {
                str = textColor;
            }
            if (TextUtils.isEmpty(str)) {
                str = "#FFFFFF";
            }
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.api.coi.h.con39", "suisepte", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.i("ConfTextUtils", O.C("suitText textColorStr:", str, " stack:", Log.getStackTraceString(e), '}'));
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            UIUtils.setViewVisibility(view, 0);
        }
    }
}
