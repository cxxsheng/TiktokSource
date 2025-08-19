package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.aweme.player.sdk.util.MediaCodecUtil;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import io.reactivex.subjects.BehaviorSubject;

/* renamed from: X.13Tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20058113Tk {
    public static PlayerTypeAbConfig LIZ;
    public static String LIZIZ;
    public static final BehaviorSubject<Integer> LIZJ = BehaviorSubject.createDefault(0);
    public static int LIZLLL = -1;
    public static int LJ = -1;
    public static String LJFF = null;

    public static int LJ() {
        return ABManager.getInstance().getIntValue(true, "player_vendor_frc_level", 31744, 0);
    }

    public static int LIZJ() {
        LIZJ.onNext(Integer.valueOf(LIZLLL + 1));
        int i = LIZLLL + 1;
        LIZLLL = i;
        return i;
    }

    public static boolean LJI() {
        if (ABManager.getInstance().getIntValue(false, "player_reuse_engine", 31744, 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        if (ABManager.getInstance().getIntValue(true, "player_v3_up_mtk_enable", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ() {
        if (ABManager.getInstance().getIntValue(true, "player_preload_v3", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        if (SharePrefCache.inst().getShowPlayerInfoUI().getCache().booleanValue() || 1 == ABManager.getInstance().getIntValue(false, "player_enable_detail_notification", 31744, 0)) {
            return true;
        }
        return false;
    }

    public static String LIZLLL() {
        JsonElement jsonElement;
        try {
            jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "player_preloader_strategy_center", 31744, JsonElement.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.pla43", "gprestr3conjstr2", "java/lang/Throwable", ProfileManager.VERSION);
            jsonElement = null;
        }
        if (jsonElement == null) {
            return null;
        }
        return jsonElement.toString();
    }

    public static boolean LJII() {
        String str;
        if (PlayerSettingCenter.INSTANCE.getMTK_DEVICE_BY_CODEC_NAME()) {
            if (MediaCodecUtil.LIZJ == null) {
                MediaCodecUtil.LIZJ = MediaCodecUtil.LIZ("video/hevc");
            }
            C20058413Tn c20058413Tn = MediaCodecUtil.LIZJ;
            if (c20058413Tn != null) {
                str = c20058413Tn.LIZ;
                if (str == null) {
                    return false;
                }
            } else {
                str = "";
            }
            if (str.contains("mtk")) {
                return true;
            }
            return false;
        }
        try {
            if (LIZIZ == null) {
                LIZIZ = Build.HARDWARE;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.pla43", "gdevhar", "java/lang/Throwable", ProfileManager.VERSION);
            LIZIZ = null;
        }
        if (LIZIZ != null && LIZIZ.toLowerCase().startsWith("mt")) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(boolean z) {
        if (LIZ == null) {
            LIZ = C20048913Pw.LIZ();
        }
        PlayerTypeAbConfig playerTypeAbConfig = LIZ;
        if (playerTypeAbConfig == null) {
            return false;
        }
        if (z) {
            if (playerTypeAbConfig.LIZJ != 1) {
                return false;
            }
        } else if (playerTypeAbConfig.LIZIZ != 1) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "play";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        int i = LJ + 1;
        LJ = i;
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
