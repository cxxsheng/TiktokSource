package X;

import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1440090nTA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XplayFloatWindowView.ViewState.values().length];
        try {
            iArr[XplayFloatWindowView.ViewState.InteractiveExpanded.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.fl.XplayFloatWindowView$ViewHolder$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XplayFloatWindowView.ViewState.InteractiveCollapsed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.xpl.fl.XplayFloatWindowView$ViewHolder$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
