package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.MainTrackBottomRightIconType;

/* renamed from: X.0SQP, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SQP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MainTrackBottomRightIconType.values().length];
        try {
            iArr[MainTrackBottomRightIconType.FILTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.ItemFrameView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MainTrackBottomRightIconType.ADJUST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.tr.w.ItemFrameView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
