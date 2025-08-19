package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import java.util.Map;

/* renamed from: X.13Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20049913Qg {
    public static boolean LIZJ(DashPlayInfo dashPlayInfo) {
        if (dashPlayInfo != null) {
            if (dashPlayInfo.LIZIZ != null) {
                return true;
            }
            if (!TextUtils.isEmpty(dashPlayInfo.LJ)) {
                return dashPlayInfo.LJIIIIZZ;
            }
            return false;
        }
        return false;
    }

    public static Object LIZ(String str, Map map) {
        try {
            Object obj = map.get(str);
            if (obj != null) {
                return obj;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.im.Utils", "getDataFromMap", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZIZ(String str, Map map) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
        return null;
    }
}
