package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.RouteType;

/* renamed from: X.1Cj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final /* synthetic */ class C2242471Cj4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RouteType.values().length];
        try {
            iArr[RouteType.CELL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.tra18.gen.InteractiveGeneralUIModelFactoryKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RouteType.COVER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.soc.v.tra18.gen.InteractiveGeneralUIModelFactoryKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RouteType.BUTTON.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.soc.v.tra18.gen.InteractiveGeneralUIModelFactoryKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RouteType.HEAD.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.soc.v.tra18.gen.InteractiveGeneralUIModelFactoryKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RouteType.SUB_CONTENT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.soc.v.tra18.gen.InteractiveGeneralUIModelFactoryKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
