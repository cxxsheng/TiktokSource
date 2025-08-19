package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06Y7, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C06Y7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ToolbarButton.values().length];
        try {
            iArr[ToolbarButton.VS_FAST_PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ReplayPlayerControlBrickService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
