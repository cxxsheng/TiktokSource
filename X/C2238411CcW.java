package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.ContentState;

/* renamed from: X.1CcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2238411CcW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ContentState.values().length];
        try {
            iArr[ContentState.EMOJI.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.edi41.q.QuickShareSwitchPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ContentState.KEYBOARD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.for1.edi41.q.QuickShareSwitchPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ContentState.NOTHING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.for1.edi41.q.QuickShareSwitchPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
