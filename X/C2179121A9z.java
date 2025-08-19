package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;

/* renamed from: X.1A9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179121A9z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMusicExternalService.SPKey.values().length];
        try {
            iArr[IMusicExternalService.SPKey.Guide.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.MusicExternalServiceImpl$createSpManager$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMusicExternalService.SPKey.ChooseMusic.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.mu.MusicExternalServiceImpl$createSpManager$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
