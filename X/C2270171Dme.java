package X;

import android.text.TextUtils;
import androidx.core.os.TraceCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;

/* renamed from: X.1Dme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270171Dme {
    public static Boolean LIZ;
    public static final ThreadLocal<LinkedList<TracePoint>> LIZIZ = new ThreadLocal<>();
    public static final int LIZJ;

    public static void LIZLLL() {
        if (LJ()) {
            TraceCompat.endSection();
        }
    }

    static {
        int i;
        if (LJ()) {
            i = 150;
        } else {
            i = 15;
        }
        LIZJ = i;
    }

    public static boolean LJ() {
        if (LIZ == null) {
            BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
            if (bdpInfoService != null) {
                LIZ = Boolean.valueOf(bdpInfoService.isDebugMode());
            } else {
                LIZ = Boolean.FALSE;
            }
            if (!LIZ.booleanValue()) {
                try {
                    if ("com.bytedance.miniapp.app".equals(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getPackageName())) {
                        LIZ = Boolean.TRUE;
                    }
                    if (LIZ.booleanValue()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Trace").getDeclaredMethod("setAppTracingAllowed", Boolean.TYPE), null, new Object[]{Boolean.TRUE});
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.bdp14.poo1", "isde", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return LIZ.booleanValue();
    }

    public static void LIZJ(TracePoint tracePoint) {
        if (LJ()) {
            StringBuilder sb = new StringBuilder();
            sb.append(tracePoint.getEventKeyName());
            sb.append(Constants.COLON_SEPARATOR);
            if (!TextUtils.isEmpty(tracePoint.sub)) {
                sb.append("(");
                sb.append(tracePoint.sub);
                sb.append(")");
            }
            if (TextUtils.isEmpty(tracePoint.trace)) {
                sb.append("Empty Trace");
            } else {
                sb.append(tracePoint.trace);
            }
            String string = sb.toString();
            if (string.length() > 120) {
                string = string.substring(0, 120);
            }
            TraceCompat.beginSection(string);
        }
    }

    public static void LIZ(LinkedList<TracePoint> linkedList, TracePoint tracePoint) {
        if (TextUtils.isEmpty(tracePoint.trace)) {
            return;
        }
        synchronized (linkedList) {
            linkedList.addFirst(tracePoint);
            while (linkedList.size() > LIZJ) {
                linkedList.removeLast();
            }
        }
    }

    public static void LIZIZ(LinkedList<TracePoint> linkedList, TracePoint tracePoint) {
        if (!TracePoint.isEnable(tracePoint.event)) {
            return;
        }
        LIZ(linkedList, tracePoint);
        if (LJ()) {
            LIZJ(tracePoint);
            LIZLLL();
        }
    }
}
