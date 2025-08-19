package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;

/* renamed from: X.0Trm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C764310Trm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyEditorApi.UIVisibilityEventScene.values().length];
        try {
            iArr[UnifyEditorApi.UIVisibilityEventScene.CROP_CROPPING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.si.UnifyEditorSidebarComponent$onCreate$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyEditorApi.UIVisibilityEventScene.TRIM_DRAGGING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.uni4.si.UnifyEditorSidebarComponent$onCreate$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyEditorApi.UIVisibilityEventScene.TRIM_RANGE_ADJUSTING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.uni4.si.UnifyEditorSidebarComponent$onCreate$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
