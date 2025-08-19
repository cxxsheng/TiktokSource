package X;

import com.bytedance.android.blender.base.core.render.BlenderBaseLynxViewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.100o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C192187100o {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BlenderBaseLynxViewType.values().length];
        try {
            iArr[BlenderBaseLynxViewType.LynxView.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bl.ba.co.ren.BlenderViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BlenderBaseLynxViewType.LynxAirView.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.bl.ba.co.ren.BlenderViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
