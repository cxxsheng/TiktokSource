package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;

/* renamed from: X.1A9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179051A9s {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IBusinessEnterEventConsumer.Event.values().length];
        try {
            iArr[IBusinessEnterEventConsumer.Event.CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBusinessEnterEventConsumer.Event.KEY_UP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBusinessEnterEventConsumer.Event.KEY_CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBusinessEnterEventConsumer.Event.SCROLL_END.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[IEnterTabPredict.SCENE.values().length];
        try {
            iArr2[IEnterTabPredict.SCENE.SCENE_KEY_DOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IEnterTabPredict.SCENE.SCENE_AFTER_FORMER_PAGE_STOP.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START.ordinal()] = 4;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET.ordinal()] = 5;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.ho.tab.mon.stat.BusinessEnterEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
