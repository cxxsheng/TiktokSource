package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.fuctiontrack.video.VideoItemView;

/* renamed from: X.0SSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C725730SSa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoItemView.LabelType.values().length];
        try {
            iArr[VideoItemView.LabelType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.vi.VideoLabelPainter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
