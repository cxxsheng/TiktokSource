package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;

/* renamed from: X.0Trg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C764250Trg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniWindowsPreviewApi.PackFrom.values().length];
        try {
            iArr[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.UnifyEditorRootComponent$packListChangedObserver$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWAP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.uni4.UnifyEditorRootComponent$packListChangedObserver$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_DELETE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.uni4.UnifyEditorRootComponent$packListChangedObserver$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
