package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.media.VideoServiceImpl;

/* renamed from: X.0wno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1798850wno {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoServiceImpl.VideoPreloadTask.State.values().length];
        try {
            iArr[VideoServiceImpl.VideoPreloadTask.State.SUCCEED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.med.VideoServiceImpl$createPreloadVideoTask$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoServiceImpl.VideoPreloadTask.State.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.med.VideoServiceImpl$createPreloadVideoTask$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
