package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;

/* renamed from: X.0e4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1078690e4G {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ViewTooltip.HideReason.values().length];
        try {
            iArr[ViewTooltip.HideReason.AUTO_CLOSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.pla9.ba.MDLunaBasePlayerFragment$collectSongDismissListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ViewTooltip.HideReason.TOUCH_OUTSIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min4.pla9.ba.MDLunaBasePlayerFragment$collectSongDismissListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
