package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Vfu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807910Vfu {
    public final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "fe-storage", 0);

    public final String LIZ(String str, String str2) {
        return this.LIZ.getString(str, str2);
    }

    public final void LIZLLL(String str, String str2) {
        this.LIZ.storeString(str, str2);
    }

    public final void LIZJ(Long l, String str) {
        this.LIZ.storeLong(str, l.longValue());
    }

    public final boolean LIZIZ(String str, Object obj) {
        if (str != null && obj != null) {
            try {
                if (obj instanceof Boolean) {
                    this.LIZ.storeBoolean(str, ((Boolean) obj).booleanValue());
                    return true;
                }
                if (obj instanceof String) {
                    LIZLLL(str, (String) obj);
                    return true;
                }
                if (obj instanceof Long) {
                    LIZJ((Long) obj, str);
                    return true;
                }
                if (!(obj instanceof Integer)) {
                    return false;
                }
                this.LIZ.storeInt(str, ((Integer) obj).intValue());
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.ut.rea10", "sa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }
}
