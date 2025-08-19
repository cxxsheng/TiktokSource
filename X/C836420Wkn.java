package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.ReplayMessageHandlePopup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C836420Wkn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReplayMessageHandlePopup.TrianglePosition.values().length];
        try {
            iArr[ReplayMessageHandlePopup.TrianglePosition.CENTER_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.bar.ReplayMessageHandlePopup$VSMessageHandlePopupDrawable$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplayMessageHandlePopup.TrianglePosition.CENTER_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.rep2.int13.dan.bar.ReplayMessageHandlePopup$VSMessageHandlePopupDrawable$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplayMessageHandlePopup.TrianglePosition.LEFT_TOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.rep2.int13.dan.bar.ReplayMessageHandlePopup$VSMessageHandlePopupDrawable$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplayMessageHandlePopup.TrianglePosition.LEFT_BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ch.rep2.int13.dan.bar.ReplayMessageHandlePopup$VSMessageHandlePopupDrawable$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplayMessageHandlePopup.TrianglePosition.RIGHT_TOP.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.ch.rep2.int13.dan.bar.ReplayMessageHandlePopup$VSMessageHandlePopupDrawable$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplayMessageHandlePopup.TrianglePosition.RIGHT_BOTTOM.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.ch.rep2.int13.dan.bar.ReplayMessageHandlePopup$VSMessageHandlePopupDrawable$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
