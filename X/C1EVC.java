package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.TouchEvent;

/* renamed from: X.1EVC, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1EVC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TouchEvent.TouchBlock.values().length];
        try {
            iArr[TouchEvent.TouchBlock.Sort.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.ZoomScrollView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TouchEvent.TouchBlock.Left.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.nlehelper.ti.ZoomScrollView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TouchEvent.TouchBlock.Right.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.edi.nlehelper.ti.ZoomScrollView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TouchEvent.TouchBlock.Center.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.edi.nlehelper.ti.ZoomScrollView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TouchEvent.TouchBlock.Null.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sho.edi.nlehelper.ti.ZoomScrollView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
