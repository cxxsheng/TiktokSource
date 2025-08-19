package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;

/* renamed from: X.0Trk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C764290Trk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyEditorApi.Function.values().length];
        try {
            iArr[UnifyEditorApi.Function.TRIM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.navigation.UnifyEditorNavigationComponent$onCreate$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyEditorApi.Function.CROP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.uni4.pa.navigation.UnifyEditorNavigationComponent$onCreate$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
