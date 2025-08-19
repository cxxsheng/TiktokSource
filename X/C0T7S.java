package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;

/* renamed from: X.0T7S, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T7S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniPackMode.values().length];
        try {
            iArr[InfiniPackMode.SINGLE_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.tas.com.InfiniMixedMaterialsPublishSaveLocalTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniPackMode.SINGLE_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wa.inf.tas.com.InfiniMixedMaterialsPublishSaveLocalTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniPackMode.MULTI.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.wa.inf.tas.com.InfiniMixedMaterialsPublishSaveLocalTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniPackMode.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.wa.inf.tas.com.InfiniMixedMaterialsPublishSaveLocalTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
