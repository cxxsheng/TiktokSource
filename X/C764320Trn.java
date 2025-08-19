package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;

/* renamed from: X.0Trn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C764320Trn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyEditorApi.UIVisibilityEventScene.values().length];
        try {
            iArr[UnifyEditorApi.UIVisibilityEventScene.TRIM_DRAGGING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.UnifyEditorTrimMultiPackLogicStrategy$uiVisibilityEventObserver$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
