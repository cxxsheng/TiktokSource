package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.ReplayMessagePopupScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIS, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReplayMessagePopupScene.values().length];
        try {
            iArr[ReplayMessagePopupScene.PORTRAIT_DANMAKU.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.bar.ReplayMessageHandlePopup$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
