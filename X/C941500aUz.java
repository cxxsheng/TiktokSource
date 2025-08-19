package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;

/* renamed from: X.0aUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C941500aUz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RenderType.values().length];
        try {
            iArr[RenderType.FIT_INSIDE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.opl.cli.l.DLiveAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RenderType.FIT_CROP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.opl.cli.l.DLiveAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RenderType.FIT_XY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.opl.cli.l.DLiveAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
