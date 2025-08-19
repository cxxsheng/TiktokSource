package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEEditor;

/* renamed from: X.0Sfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C731510Sfy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VEEditor.SEEK_MODE.values().length];
        try {
            iArr[VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.as.ed.ASNLEEditorArbiterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.as.ed.ASNLEEditorArbiterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LAST_UpdateInOut.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.as.ed.ASNLEEditorArbiterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
