package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.poi.anchor.common.frequecycontrol.DefFrequencyControlManager;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.poi.model.BubbleDisplayTime;
import com.ss.android.ugc.aweme.poi.model.BubbleStruct;
import com.ss.android.ugc.aweme.poi.model.FrequencyControlStruct;
import com.ss.android.ugc.aweme.poi.model.LifeExtra;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16As, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20773916As {
    public static int LIZIZ(BubbleStruct bubbleStruct, String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String textColor = bubbleStruct.getTextColor();
        if (textColor == null) {
            textColor = str;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.vc.po.pop14", "gcor2tecol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "poiBubbleColorParseError,color:".concat(textColor));
        }
        if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor < 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        }
        return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
    }

    public static C20774016At LIZ(Aweme aweme, boolean z) {
        long jLongValue;
        Long startSeconds;
        Long totalSeconds;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        BubbleStruct bubbleStructLIZJ = LIZJ(aweme, false, z);
        if (bubbleStructLIZJ == null) {
            C20774016At c20774016At = C20774016At.LJIIIZ;
            return C20774116Au.LIZ();
        }
        int type = bubbleStructLIZJ.getType();
        String text = bubbleStructLIZJ.getText();
        if (text != null) {
            str = text;
        }
        int iLIZIZ = LIZIZ(bubbleStructLIZJ, "#FFFFFF");
        int iLIZIZ2 = LIZIZ(bubbleStructLIZJ, "#393B44");
        BubbleDisplayTime displayTime = bubbleStructLIZJ.getDisplayTime();
        long jLongValue2 = 0;
        if (displayTime != null && (totalSeconds = displayTime.getTotalSeconds()) != null) {
            jLongValue = totalSeconds.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jLongValue * 1000;
        BubbleDisplayTime displayTime2 = bubbleStructLIZJ.getDisplayTime();
        if (displayTime2 != null && (startSeconds = displayTime2.getStartSeconds()) != null) {
            jLongValue2 = startSeconds.longValue();
        }
        return new C20774016At(type, aid, true, str, iLIZIZ, iLIZIZ2, j, 1000 * jLongValue2, bubbleStructLIZJ.getFrequencyControl());
    }

    public static BubbleStruct LIZJ(Aweme aweme, boolean z, boolean z2) {
        boolean zBooleanValue;
        PoiStruct poiStruct;
        LifeExtra lifeExtra;
        BubbleStruct bubble;
        BubbleDisplayTime displayTime;
        BubbleDisplayTime displayTime2;
        Long totalSeconds;
        String labelInfo;
        Boolean boolLJIILJJIL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PoiVideoSetting.LIZ.getClass();
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = PoiVideoSetting.LJFF();
        if (poiVideoSettingEntityLJFF != null && (boolLJIILJJIL = poiVideoSettingEntityLJFF.LJIILJJIL()) != null) {
            zBooleanValue = boolLJIILJJIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            ALog.d("PopSF", "popUpViewDisable in PoiVideoSetting");
            return null;
        }
        if (z2) {
            poiStruct = aweme.getPoiAnchorStructV2();
        } else {
            poiStruct = aweme.getPoiStruct();
        }
        if (aweme.isAd()) {
            ALog.i("PopSF", "isAd,just return");
            return null;
        }
        if (poiStruct != null && (lifeExtra = poiStruct.getLifeExtra()) != null && (bubble = lifeExtra.getBubble()) != null) {
            FrequencyControlStruct frequencyControl = bubble.getFrequencyControl();
            if (frequencyControl == null) {
                ALog.e("PopSF", "frequencyControl is null,just return");
                return null;
            }
            if (TextUtils.isEmpty(bubble.getText())) {
                EnsureManager.ensureNotReachHere("emptyBubbleText", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bubbleStruct", FormatExtensionKtKt.toJSONString(bubble))));
                return null;
            }
            BubbleDisplayTime displayTime3 = bubble.getDisplayTime();
            if (displayTime3 != null && displayTime3.getStartSeconds() != null && (displayTime = bubble.getDisplayTime()) != null && displayTime.getTotalSeconds() != null && (displayTime2 = bubble.getDisplayTime()) != null && (totalSeconds = displayTime2.getTotalSeconds()) != null && totalSeconds.longValue() > 0) {
                if (z) {
                    RelationDynamicLabel relationLabel = aweme.getRelationLabel();
                    if (relationLabel != null) {
                        labelInfo = relationLabel.getLabelInfo();
                    } else {
                        labelInfo = null;
                    }
                    if (!TextUtils.isEmpty(labelInfo)) {
                        ALog.i("PopSF", "concernTag and hasTagInfo");
                        return null;
                    }
                }
                try {
                    C1670630tT0.LIZ.getClass();
                    if (!C1670630tT0.LIZJ(aweme)) {
                        DefFrequencyControlManager defFrequencyControlManager = AnonymousClass1693.LIZ;
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                        C1759410vmC c1759410vmCLIZ = defFrequencyControlManager.LIZ(curUserId, new C1759170vlo(frequencyControl.getType(), frequencyControl.getEntity(), frequencyControl.getShowTimes()));
                        if (!c1759410vmCLIZ.LIZIZ || !c1759410vmCLIZ.LIZ) {
                            return null;
                        }
                        ALog.i("PopSF", "has valid bubble,return it!");
                        return bubble;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.vc.po.pop14", "gvalpopi", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "isNeedShowLandscapeIconException");
                }
                ALog.w("PopSF", "try detect can show but show landscape icon now");
                return null;
            }
            EnsureManager.ensureNotReachHere("bubbleEmptyOrInvalidDisplayTime", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bubbleStruct", FormatExtensionKtKt.toJSONString(bubble))));
            return null;
        }
        ALog.d("PopSF", "bubble null,just return");
        return null;
    }
}
