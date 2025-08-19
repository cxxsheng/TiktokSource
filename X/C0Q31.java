package X;

import com.bytedance.android.live.liveinteract.plantform.dynamicframe.JSEventConsumer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q31, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q31 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JSEventConsumer.values().length];
        try {
            iArr[JSEventConsumer.RootWidget.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.MultiLinkMainHybridCardManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JSEventConsumer.LogicWidget.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.dyn.MultiLinkMainHybridCardManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JSEventConsumer.FeedRootWidget.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.pla4.dyn.MultiLinkMainHybridCardManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JSEventConsumer.RenderWidget.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.pla4.dyn.MultiLinkMainHybridCardManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JSEventConsumer.Dual.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.pla4.dyn.MultiLinkMainHybridCardManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
