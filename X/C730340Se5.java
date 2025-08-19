package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.preview.RefreshLevel;

/* renamed from: X.0Se5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C730340Se5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshLevel.values().length];
        try {
            iArr[RefreshLevel.PREVIEW_PANEL_INTERNAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.pre2.PreviewPanelViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshLevel.PREVIEW_PANEL_AND_VE_SEQUENCE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.pre2.PreviewPanelViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshLevel.ALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.pre2.PreviewPanelViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
