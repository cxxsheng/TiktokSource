package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;

/* renamed from: X.0RE5, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RE5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EnableMode.values().length];
        try {
            iArr[EnableMode.ENABLEMOEE_FORCE_OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.dsl.RecordComposerExtensionKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EnableMode.ENABLEMOEE_FORCE_CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.dsl.RecordComposerExtensionKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
