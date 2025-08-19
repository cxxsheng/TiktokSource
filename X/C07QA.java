package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.PanelType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07QA, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C07QA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PanelType.values().length];
        try {
            iArr[PanelType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.pre.InputDanmuTextPresenter$panelSwitchListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PanelType.KEYBOARD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.rep2.int13.dan.sen4.pre.InputDanmuTextPresenter$panelSwitchListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
