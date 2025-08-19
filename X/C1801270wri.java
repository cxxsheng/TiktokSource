package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.social.room.RoomGameHelper;

/* renamed from: X.0wri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1801270wri {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RoomGameHelper.SourceType.values().length];
        try {
            iArr[RoomGameHelper.SourceType.IM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.so.r.RoomGameHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
