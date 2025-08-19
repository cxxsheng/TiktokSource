package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07Nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1894007Nf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PaidSceneEnum.values().length];
        try {
            iArr[PaidSceneEnum.PAID_REPLAY_ROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.watchcard.rep2.PaidReplayRoomTempWatchCard$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PaidSceneEnum.PAID_REPLAY_CAMERA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.pai.abl.watchcard.rep2.PaidReplayRoomTempWatchCard$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.vsc.pai.abl.watchcard.rep2.PaidReplayRoomTempWatchCard$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.vsc.pai.abl.watchcard.rep2.PaidReplayRoomTempWatchCard$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
