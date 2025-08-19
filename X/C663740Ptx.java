package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ptx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C663740Ptx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MicSeatScene.values().length];
        try {
            iArr[MicSeatScene.AUDIO_LINK_ANCHOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.com.vie54.RandomEmojiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MicSeatScene.AUDIO_LINK_C_POSITION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.rev1.com.vie54.RandomEmojiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MicSeatScene.AUDIO_LINK_C_POSITION_V2.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.rev1.com.vie54.RandomEmojiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MicSeatScene.VIDEO_LINK_EQUAL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.rev1.com.vie54.RandomEmojiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MicSeatScene.AUDIO_LINK_LARGE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.rev1.com.vie54.RandomEmojiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MicSeatScene.AUDIO_LINK.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.liv1.rev1.com.vie54.RandomEmojiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MicSeatScene.VIDEO_LINK.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.liv1.rev1.com.vie54.RandomEmojiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
