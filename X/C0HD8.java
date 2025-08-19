package X;

import android.os.SystemProperties;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HD8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HD8 {
    public static volatile C0HD8 LJIIIIZZ;
    public double LIZ = -1.0d;
    public double LIZIZ = -1.0d;
    public double LIZJ = -1.0d;
    public volatile Object LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public static C0HD8 LIZIZ() {
        if (LJIIIIZZ == null) {
            synchronized (C0HD8.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C0HD8();
                }
            }
        }
        return LJIIIIZZ;
    }

    public final boolean LJ() {
        if (TextUtils.isEmpty(this.LJII)) {
            this.LJII = LIZ("ro.build.version.emui");
        }
        return !TextUtils.isEmpty(this.LJII);
    }

    public final boolean LJFF() {
        if (TextUtils.isEmpty(this.LJI)) {
            this.LJI = LIZ("ro.vivo.os.build.display.id");
        }
        return !TextUtils.isEmpty(this.LJI);
    }

    public final boolean LJIIIIZZ() {
        if (TextUtils.isEmpty(this.LJ)) {
            this.LJ = SystemProperties.get("ro.miui.ui.version.name", "");
        }
        return !TextUtils.isEmpty(this.LJ);
    }

    public final Object LIZLLL() {
        if (this.LIZLLL == null) {
            synchronized (C0HD8.class) {
                if (this.LIZLLL == null) {
                    try {
                        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").newInstance();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.ut.rom4", "getSystemProperties", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
        return this.LIZLLL;
    }

    public final int LIZJ() {
        if (!LJIIIIZZ()) {
            return -1;
        }
        try {
            if (TextUtils.isEmpty(this.LJ) || this.LJ.length() < 2) {
                return -1;
            }
            String strSubstring = this.LJ.substring(1);
            if (strSubstring.indexOf(".") > 0) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf("."));
            }
            int i = Integer.parseInt(strSubstring);
            if (i >= 100) {
                return i / 10;
            }
            return i;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.rom4", "gmiuve", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public final boolean LJI() {
        if (!LJ()) {
            return false;
        }
        try {
            if (this.LIZ == -1.0d) {
                if (TextUtils.isEmpty(this.LJII)) {
                    return false;
                }
                String str = this.LJII;
                String strSubstring = str.substring(str.indexOf("_") + 1);
                if (strSubstring.indexOf(".") > 0) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf("."));
                }
                this.LIZ = Double.parseDouble(strSubstring);
            }
            if (this.LIZ < 10.0d) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.rom4", "isHigherEmui10", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LJII() {
        if (!LJFF()) {
            return false;
        }
        try {
            if (this.LIZJ == -1.0d && !TextUtils.isEmpty(this.LJI) && this.LJI.length() >= 2) {
                String str = this.LJI;
                String strSubstring = str.substring(str.indexOf("_") + 1);
                if (strSubstring.indexOf(".") > 0) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf("."));
                }
                this.LIZJ = Double.parseDouble(strSubstring);
            }
            if (this.LIZJ > 4.0d) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.rom4", "isLessFuntouch4", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final String LIZ(String str) {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.rom4", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Object objLIZLLL = LIZLLL();
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objLIZLLL.getClass().getMethod(FetchV3Method.METHOD_GET, String.class), objLIZLLL, new Object[]{str});
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.ut.rom4", "g", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pus.ut.rom4", "g", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
    }
}
