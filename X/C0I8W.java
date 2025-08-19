package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;

/* renamed from: X.0I8W, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8W extends C0I8V {
    public static String LJIIIZ;
    public static JSONArray LJIIJ;
    public static String[] LJIIJJI;
    public static String LJIIL;

    public final String LJ() {
        if (!StringUtils.isEmpty(LJIIL)) {
            return LJIIL;
        }
        try {
            String strLJIJ = C453330HjM.LJIJ(this.LIZ);
            if (!StringUtils.isEmpty(strLJIJ)) {
                new StringBuilder();
                strLJIJ = O.C(strLJIJ, this.LJ);
            }
            LJIIL = strLJIJ;
            return strLJIJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.DeviceParamsProvider", "getSerialNumber", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String LJI() {
        if (!StringUtils.isEmpty(LJIIIZ)) {
            return LJIIIZ;
        }
        try {
            String strLJIIL = C453330HjM.LJIIL(this.LIZ);
            if (!StringUtils.isEmpty(strLJIIL)) {
                new StringBuilder();
                strLJIIL = O.C(strLJIIL, this.LJ);
            }
            LJIIIZ = strLJIIL;
            return strLJIIL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.DeviceParamsProvider", "getUdId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String[] LJFF() {
        String[] strArr = LJIIJJI;
        if (strArr != null && strArr.length > 0) {
            return strArr;
        }
        try {
            String[] strArrLJIJJ = C453330HjM.LJIJJ(this.LIZ);
            if (strArrLJIJJ == null) {
                strArrLJIJJ = new String[0];
            }
            for (int i = 0; i < strArrLJIJJ.length; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strArrLJIJJ[i]);
                sb.append(this.LJ);
                strArrLJIJJ[i] = StringBuilderCache.release(sb);
            }
            LJIIJJI = strArrLJIJJ;
            return strArrLJIJJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.DeviceParamsProvider", "gsim1ser4num2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public C0I8W(Context context, boolean z) {
        super(context, z);
    }
}
