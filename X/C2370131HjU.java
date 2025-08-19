package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2370131HjU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ToolbarBubbleManager.BubbleInfo.State.values().length];
        try {
            iArr[ToolbarBubbleManager.BubbleInfo.State.SHOW_REQUESTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.ToolbarBubbleManager$BubbleInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ToolbarBubbleManager.BubbleInfo.State.DISMISSED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.to.ToolbarBubbleManager$BubbleInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
