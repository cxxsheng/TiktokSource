package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;

/* renamed from: X.10G2, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10G2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PadMultiScreenState.values().length];
        try {
            iArr[PadMultiScreenState.PAD_MULTI_STATE_OPENED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ho.gri.PadHomepageGridServiceImpl$registerInternalSplitListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadMultiScreenState.PAD_MULTI_STATE_CLOSED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.ho.gri.PadHomepageGridServiceImpl$registerInternalSplitListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
