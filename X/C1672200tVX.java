package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.util.QBindState;

/* renamed from: X.0tVX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1672200tVX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QBindState.values().length];
        try {
            iArr[QBindState.SYNC_BIND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.uti.QIPresenterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QBindState.ASYNC_BIND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.kiw.uti.QIPresenterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QBindState.SYNC_UNBIND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.kiw.uti.QIPresenterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QBindState.ASYNC_UNBIND.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.kiw.uti.QIPresenterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
