package X;

import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21175117n0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ExchangeType.values().length];
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_FANS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.exc4.saa1.CashExchangeDialogNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_RED_PACKET.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rec5.exc4.saa1.CashExchangeDialogNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_LOTTERY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.rec5.exc4.saa1.CashExchangeDialogNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_GIFT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.rec5.exc4.saa1.CashExchangeDialogNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_FAST_GIFT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.rec5.exc4.saa1.CashExchangeDialogNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_GIFT_GUIDE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.rec5.exc4.saa1.CashExchangeDialogNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExchangeType.EXCHANGE_TYPE_BARRAGE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.rec5.exc4.saa1.CashExchangeDialogNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
