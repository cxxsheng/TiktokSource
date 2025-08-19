package X;

import android.content.ComponentName;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.redbadge.RedBadgerException;

/* renamed from: X.0H9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC440760H9z implements C0HA0 {
    public abstract int LIZLLL(ComponentName componentName, Context context);

    public boolean LJ(int i) {
        return true;
    }

    public boolean LIZJ(ComponentName componentName, int i, Context context) {
        if (context != null && componentName != null) {
            if (i <= 0) {
                C0HZA.LIZIZ("CnHomeBadger", "count must bigger than 0");
                return false;
            }
            try {
                int iLIZLLL = LIZLLL(componentName, context);
                if (iLIZLLL >= 0) {
                    LIZIZ(componentName, iLIZLLL + i, context);
                    return true;
                }
            } catch (RedBadgerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.CnHomeBadger", "addRedBadgeNumber", "com/ss/android/newmedia/redbadge/RedBadgerException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return false;
        }
        C0HZA.LIZIZ("CnHomeBadger", "args is null");
        return false;
    }

    public boolean LJFF(ComponentName componentName, int i, Context context) {
        if (context != null && componentName != null) {
            if (i <= 0) {
                C0HZA.LIZIZ("CnHomeBadger", "count must bigger than 0");
                return false;
            }
            try {
                int iLIZLLL = LIZLLL(componentName, context);
                int i2 = iLIZLLL - i;
                if (i2 < 0) {
                    C0HZA.LIZIZ("CnHomeBadger", "cur badge number is " + iLIZLLL + " but try to reduce " + i + ", can't do it");
                    return false;
                }
                LIZIZ(componentName, i2, context);
                return true;
            } catch (RedBadgerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.CnHomeBadger", "reduceRedBadgeNumber", "com/ss/android/newmedia/redbadge/RedBadgerException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        C0HZA.LIZIZ("CnHomeBadger", "args is null");
        return false;
    }
}
