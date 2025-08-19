package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;

/* renamed from: X.1AD0, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AD0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProcessType.values().length];
        try {
            iArr[ProcessType.REPLACE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.reducer.ChangeUIStateReducerKt$ChangePageUIStateReducer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProcessType.APPEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.reducer.ChangeUIStateReducerKt$ChangePageUIStateReducer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProcessType.GRID_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ml.vi.cha1.reducer.ChangeUIStateReducerKt$ChangePageUIStateReducer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProcessType.REMOVE_LIST_LAST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ml.vi.cha1.reducer.ChangeUIStateReducerKt$ChangePageUIStateReducer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
