package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.core.SCXMgr;

/* renamed from: X.12RW, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C12RW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SCXMgr.EngineType.values().length];
        try {
            iArr[SCXMgr.EngineType.Xplay.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.WorldController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SCXMgr.EngineType.SC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.world.WorldController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
