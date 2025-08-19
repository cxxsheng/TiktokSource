package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegateStatus;

/* renamed from: X.0u1K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1691910u1K {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SeriesVipWithIaaBottomActionDelegateStatus.values().length];
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_DOUBLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeriesVipWithIaaBottomActionDelegateStatus.OPEN_BUY_SERIES_VIP_PANEL.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.pay.adc.bot23.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
