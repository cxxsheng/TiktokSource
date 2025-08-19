package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;

/* renamed from: X.0STf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C726040STf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HorizontallyState.values().length];
        try {
            iArr[HorizontallyState.NULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.ItemTrackLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
