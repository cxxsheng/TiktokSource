package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.base.view.MutexSeekBar;

/* renamed from: X.0SVB, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SVB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MutexSeekBar.TouchArea.values().length];
        try {
            iArr[MutexSeekBar.TouchArea.LEFT_INDICATOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.v.MutexSeekBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MutexSeekBar.TouchArea.RIGHT_INDICATOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.ba.v.MutexSeekBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
