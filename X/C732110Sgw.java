package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.SlotChangeType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Sgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C732110Sgw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlotChangeType.values().length];
        try {
            iArr[SlotChangeType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.gen13.log1.GenericTemplateTrackChangeSynchronizer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotChangeType.UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.gen13.log1.GenericTemplateTrackChangeSynchronizer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotChangeType.DELETE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.gen13.log1.GenericTemplateTrackChangeSynchronizer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
