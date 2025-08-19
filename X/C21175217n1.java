package X;

import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21175217n1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ExchangeType.values().length];
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_GIFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.inc4.et.IncentiveExchangeSendLogFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_BARRAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.inc4.et.IncentiveExchangeSendLogFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_FANS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.inc4.et.IncentiveExchangeSendLogFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_RED_PACKET.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.inc4.et.IncentiveExchangeSendLogFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_LOTTERY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.inc4.et.IncentiveExchangeSendLogFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_LOTTERY_JOIN_FANS.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.inc4.et.IncentiveExchangeSendLogFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_FANS_SEND_GIFT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.inc4.et.IncentiveExchangeSendLogFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
