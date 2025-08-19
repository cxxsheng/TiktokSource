package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.xiaomi.push.BuildConfig;

/* renamed from: X.12RX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RX {
    public static C1602880rhj LIZ;

    public static void LIZIZ() {
        LogUtil.LIZ("MessageManger", "startMessage");
        C1602880rhj c1602880rhj = LIZ;
        if (c1602880rhj != null) {
            c1602880rhj.startMessage();
        }
    }

    public static boolean LIZ() {
        LogUtil.LIZ("MessageManger", BuildConfig.BUILD_TYPE);
        try {
            C1602880rhj c1602880rhj = LIZ;
            if (c1602880rhj != null) {
                c1602880rhj.release();
                LIZ = null;
                return true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.mes.MessageManger", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("MessageManger", "release, error", th);
            return false;
        }
    }
}
