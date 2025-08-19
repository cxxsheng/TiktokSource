package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.music.MusicApplyType;

/* renamed from: X.0Gqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C432420Gqj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicApplyType.values().length];
        try {
            iArr[MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.InfiniMusicPreloadComponent$preload$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicApplyType.MUSIC_APPLY_TYPE_BUBBLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.mu.InfiniMusicPreloadComponent$preload$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
