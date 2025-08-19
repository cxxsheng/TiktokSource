package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1897807Or {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITabView.Scene.values().length];
        try {
            iArr[ITabView.Scene.SCENE_PORTRAIT_HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraPage$getItemDecoration$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITabView.Scene.SCENE_LANDSCAPE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraPage$getItemDecoration$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITabView.Scene.SCENE_PORTRAIT_VERTICAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraPage$getItemDecoration$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITabView.Scene.SCENE_PAD_LANDSCAPE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.vsc.com3.mul100.lin43.ui.MultiCameraPage$getItemDecoration$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
