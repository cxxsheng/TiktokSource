package X;

import com.ss.android.ad.splash.unit.resource.ComplianceStyleResourceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.TwistInfo;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;

/* renamed from: X.18al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21354018al {
    public static TwistInfo.TwistImageInfo LIZIZ(AwemeSplashInfo.TwistImageInfo twistImageInfo) {
        if (twistImageInfo == null) {
            return null;
        }
        return new TwistInfo.TwistImageInfo(twistImageInfo.getUrlList(), twistImageInfo.getUri(), BalanceExecutionNormalLow.ID, BalanceExecutionNormalLow.ID);
    }

    public static TwistInfo LIZJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        AwemeSplashInfo.TwistInfo twistInfo;
        TwistInfo.ResourcePosition resourcePosition;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            TwistInfo twistInfo2 = awemeRawAdLIZIZ.getTwistInfo();
            if (twistInfo2 != null) {
                TwistInfo.ResourcePosition guideImagePoint = twistInfo2.getGuideImagePoint();
                if (guideImagePoint != null) {
                    if (guideImagePoint.getCenterY() < 0.333d) {
                        guideImagePoint.setCenterY(0.333f);
                    }
                    if (guideImagePoint.getCenterY() > 0.583d) {
                        guideImagePoint.setCenterY(0.583f);
                    }
                }
                return twistInfo2;
            }
            AwemeSplashInfo splashInfo = awemeRawAdLIZIZ.getSplashInfo();
            if (splashInfo != null && (newStyleInfo = splashInfo.getNewStyleInfo()) != null && (twistInfo = newStyleInfo.getTwistInfo()) != null) {
                TwistInfo.TwistImageInfo twistImageInfoLIZIZ = LIZIZ(twistInfo.getFirstImageInfo());
                TwistInfo.TwistImageInfo twistImageInfoLIZIZ2 = LIZIZ(twistInfo.getSecondImageInfo());
                TwistInfo.TwistImageInfo twistImageInfoLIZIZ3 = LIZIZ(twistInfo.getThirdImageInfo());
                int styleEdition = twistInfo.getStyleEdition();
                int twistAngleX = twistInfo.getTwistAngleX();
                int twistAngleY = twistInfo.getTwistAngleY();
                int twistAngleZ = twistInfo.getTwistAngleZ();
                TwistInfo.TwistImageInfo twistImageInfoLIZIZ4 = LIZIZ(twistInfo.getTwistImageInfo());
                String twistText = twistInfo.getTwistText();
                TwistInfo.TwistImageInfo twistImageInfoLIZIZ5 = LIZIZ(twistInfo.getGuideImageInfo());
                String guideImageColor = twistInfo.getGuideImageColor();
                String guideText = twistInfo.getGuideText();
                AwemeSplashInfo.ResourcePosition guideImagePoint2 = twistInfo.getGuideImagePoint();
                if (guideImagePoint2 != null) {
                    if (guideImagePoint2.getCenterY() < 0.333d) {
                        guideImagePoint2.setCenterY(0.333f);
                    }
                    if (guideImagePoint2.getCenterY() > 0.583d) {
                        guideImagePoint2.setCenterY(0.583f);
                    }
                    resourcePosition = new TwistInfo.ResourcePosition(guideImagePoint2.getCenterX(), guideImagePoint2.getCenterY());
                } else {
                    resourcePosition = null;
                }
                return new TwistInfo(twistImageInfoLIZIZ, twistImageInfoLIZIZ2, twistImageInfoLIZIZ3, styleEdition, twistAngleX, twistAngleY, twistAngleZ, twistImageInfoLIZIZ4, twistText, twistImageInfoLIZIZ5, guideImageColor, guideText, resourcePosition, twistInfo.getTwistDelayTime(), 0, 0, 0, null, 1.0f, 0L, 0.0f, 0.0f, 0, 0, null);
            }
            return null;
        }
        return null;
    }

    public static void LIZ(Aweme aweme, C21353718ai c21353718ai) {
        int endTime;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        C21363918cM c21363918cM = new C21363918cM();
        c21363918cM.LIZ = 13;
        c21363918cM.LJIIIIZZ = c21353718ai;
        C21363818cL c21363818cLLIZ = c21363918cM.LIZ();
        ComplianceStyleResourceManager value = ComplianceStyleResourceManager.LIZ.getValue();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            endTime = splashInfo.getEndTime();
        } else {
            endTime = 604800;
        }
        value.getClass();
        ComplianceStyleResourceManager.LIZ(c21363818cLLIZ, endTime * 1000);
    }
}
