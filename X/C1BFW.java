package X;

import com.ss.android.ugc.aweme.c2feed.exp.AutoRefreshConfig;
import com.ss.android.ugc.aweme.c2feed.exp.C2AutoRefreshConfigExp;
import com.ss.android.ugc.aweme.c2feed.exp.TimeConfig;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BFW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BFW {
    public static final HashMap<String, Long> LIZ = new HashMap<>();
    public static final HashMap<String, C1B8G> LIZIZ = new HashMap<>();

    public static void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ.put(scene, Long.valueOf(System.currentTimeMillis()));
    }

    public static boolean LIZ(String scene) {
        boolean zContains;
        Long l;
        TimeConfig timeConfig;
        int rec;
        TimeConfig timeConfig2;
        TimeConfig timeConfig3;
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap<String, C1B8G> map = LIZIZ;
        C1B8G c1b8g = map.get(scene);
        if (c1b8g != null) {
            zContains = c1b8g.LIZ();
        } else {
            List<String> enableScene = ((AutoRefreshConfig) C2AutoRefreshConfigExp.LIZIZ.getValue()).getEnableScene();
            if (enableScene != null) {
                zContains = enableScene.contains(scene);
            }
            return false;
        }
        if (zContains && (l = LIZ.get(scene)) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                C1B8G c1b8g2 = map.get(scene);
                if (c1b8g2 != null) {
                    rec = c1b8g2.LIZIZ();
                } else {
                    int iHashCode = scene.hashCode();
                    if (iHashCode != -896835954) {
                        if (iHashCode != 625896011) {
                            if (iHashCode == 836621491 && scene.equals("homepage_video_hotsoon") && (timeConfig3 = ((AutoRefreshConfig) C2AutoRefreshConfigExp.LIZIZ.getValue()).getTimeConfig()) != null) {
                                rec = timeConfig3.getHotsoon();
                            }
                        } else if (scene.equals("homepage_hangout") && (timeConfig2 = ((AutoRefreshConfig) C2AutoRefreshConfigExp.LIZIZ.getValue()).getTimeConfig()) != null) {
                            rec = timeConfig2.getHangout();
                        }
                    } else if (scene.equals("homepage_square") && (timeConfig = ((AutoRefreshConfig) C2AutoRefreshConfigExp.LIZIZ.getValue()).getTimeConfig()) != null) {
                        rec = timeConfig.getRec();
                    }
                    return false;
                }
                if (rec <= 0 || System.currentTimeMillis() - jLongValue < rec * 1000) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
