package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.widget.TrackStyle;

/* renamed from: X.0SRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C725580SRl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrackStyle.values().length];
        try {
            iArr[TrackStyle.LINE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.MultiCustomTrackLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackStyle.CLIP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.tr.w.MultiCustomTrackLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
