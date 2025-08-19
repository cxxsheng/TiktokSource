package X;

import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZR0, reason: invalid class name */
/* loaded from: classes16.dex */
public /* synthetic */ class C0ZR0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IECPlayerViewService.RenderViewType.values().length];
        try {
            iArr[IECPlayerViewService.RenderViewType.TEXTURE_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.ada.im.ada2.reverse.pl.ECLivePlayerViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IECPlayerViewService.RenderViewType.SURFACE_VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.ada.im.ada2.reverse.pl.ECLivePlayerViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IECPlayerViewService.RenderViewType.KEEP_TEXTURE_RENDER_VIEW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.ada.im.ada2.reverse.pl.ECLivePlayerViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
