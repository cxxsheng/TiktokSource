package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;

/* renamed from: X.134s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199939134s {
    public static String LIZ;

    public static double LIZJ() {
        return AudioUtils.getVolume();
    }

    public static String LIZ() {
        if (LIZ == null) {
            LIZ = RegionHelper.LIZIZ();
        }
        return LIZ;
    }

    public static int LIZIZ() {
        return Math.max(C20049013Px.LIZLLL(), 0);
    }

    public static float LIZLLL() {
        return SimPlayerConfigCenter.instance().LIZ().getVolLoudUnity();
    }

    public static boolean LJ() {
        return AudioUtils.isMusicMuted(AppContextManager.INSTANCE.getApplicationContext());
    }
}
