package X;

import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import com.bytedance.android.live.recharge.platform.service.PayService;
import com.bytedance.android.live.recharge.widget.RechargePanelWidgetComposite;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21172817md {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;

    static {
        int[] iArr = new int[RechargePanelWidgetComposite.Mode.values().length];
        try {
            iArr[RechargePanelWidgetComposite.Mode.NO_PASSWORD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[Order.State.values().length];
        try {
            iArr2[Order.State.Successful.ordinal()] = 1;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Order.State.Failed.ordinal()] = 2;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Order.State.Canceled.ordinal()] = 3;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[IExchangeService.ExchangeProgress.values().length];
        try {
            iArr3[IExchangeService.ExchangeProgress.START.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[PayService.PayProgress.values().length];
        try {
            iArr4[PayService.PayProgress.START.ordinal()] = 1;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[PayService.PayProgress.QUERY_ORDER.ordinal()] = 2;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[PayService.PayProgress.SHOW_CASHIER.ordinal()] = 3;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.l.rec5.w.RechargePanelWidgetComposite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
    }
}
