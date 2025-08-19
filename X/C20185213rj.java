package X;

import com.ss.android.ugc.aweme.commerce.sdk.videosession.VideoPlayView;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20185213rj {
    public static final C20185213rj LIZ = new C20185213rj();
    public static final HashMap<String, C20185313rk> LIZIZ = new HashMap<>();

    public static C20185313rk LIZIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return LIZIZ.get(sessionId);
    }

    public static void LIZ(String sessionId) {
        VideoPlayView videoPlayView;
        IPlayerManager iPlayerManager;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C20185313rk c20185313rk = LIZIZ.get(sessionId);
        if (c20185313rk != null && (videoPlayView = c20185313rk.LIZLLL) != null) {
            C20183213rP c20183213rP = videoPlayView.c;
            if (c20183213rP != null && (iPlayerManager = c20183213rP.LIZLLL) != null) {
                iPlayerManager.resumePlay();
            }
            videoPlayView.LIZ();
        }
    }
}
