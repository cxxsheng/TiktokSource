package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.components.album.selector.viewmodel.MaterialSelectedState;

/* renamed from: X.1A9V, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1A9V {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MaterialSelectedState.values().length];
        try {
            iArr[MaterialSelectedState.SELECTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.sel.vie1.MaterialSelectedState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MaterialSelectedState.NON_SELECTED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.com7.al.sel.vie1.MaterialSelectedState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
